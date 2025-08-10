package com.ideasprojects.caesar_londono_20250809.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.ideasprojects.caesar_londono_20250809.MainActivity
import com.ideasprojects.caesar_londono_20250809.R
import com.ideasprojects.caesar_londono_20250809.domain.repository.PromotionRepository
import com.ideasprojects.caesar_londono_20250809.notification.PromotionNotificationManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class PromotionNotificationService : Service() {

    @Inject
    lateinit var promotionRepository: PromotionRepository
    
    @Inject
    lateinit var notificationManager: PromotionNotificationManager

    private val serviceScope = CoroutineScope(Dispatchers.IO + Job())
    private var notificationJob: Job? = null

    companion object {
        const val FOREGROUND_SERVICE_ID = 1000
        const val FOREGROUND_CHANNEL_ID = "promotion_service_channel"
        const val FOREGROUND_CHANNEL_NAME = "Servicio de Promociones"
        const val NOTIFICATION_INTERVAL_MS = 120_000L // 120 segundos

        fun startService(context: Context) {
            val intent = Intent(context, PromotionNotificationService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }

        fun stopService(context: Context) {
            val intent = Intent(context, PromotionNotificationService::class.java)
            context.stopService(intent)
        }
    }

    override fun onCreate() {
        super.onCreate()
        createForegroundNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(FOREGROUND_SERVICE_ID, createForegroundNotification())
        startPromotionNotifications()
        return START_STICKY // El servicio se reinicia si es terminado por el sistema
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        super.onDestroy()
        notificationJob?.cancel()
    }

    private fun createForegroundNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                FOREGROUND_CHANNEL_ID,
                FOREGROUND_CHANNEL_NAME,
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Canal para el servicio de notificaciones de promociones"
                setShowBadge(false)
            }
            
            val systemNotificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            systemNotificationManager.createNotificationChannel(channel)
        }
    }

    private fun createForegroundNotification(): Notification {
        val intent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, FOREGROUND_CHANNEL_ID)
            .setContentTitle("IACC Airlines")
            .setContentText("Buscando nuevas promociones de vuelos...")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }

    private fun startPromotionNotifications() {
        notificationJob = serviceScope.launch {
            var notificationCount = 1
            
            while (true) {
                try {
                    // Obtener promociones desde el Flow
                    val promotions = promotionRepository.getPromotions().first()
                    
                    if (promotions.isNotEmpty()) {
                        val randomPromotion = promotions.random()
                        val title = "¡Nueva Promoción IACC Airlines!"
                        val message = "Vuelo ${randomPromotion.origin} → ${randomPromotion.destination} desde $${randomPromotion.price}"
                        
                        notificationManager.sendPromotionNotification(title, message)
                        
                        // Log para debugging (opcional)
                        println("Notificación #$notificationCount enviada: $message")
                        notificationCount++
                    }
                    
                    // Esperar 120 segundos antes de la siguiente notificación
                    delay(NOTIFICATION_INTERVAL_MS)
                    
                } catch (e: Exception) {
                    e.printStackTrace()
                    // En caso de error, esperar antes de reintentar
                    delay(NOTIFICATION_INTERVAL_MS)
                }
            }
        }
    }
}
