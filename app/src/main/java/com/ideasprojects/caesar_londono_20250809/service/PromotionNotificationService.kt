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
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class PromotionNotificationService : Service() {

    private val serviceScope = CoroutineScope(Dispatchers.IO + Job())
    private var notificationJob: Job? = null

    companion object {
        const val FOREGROUND_SERVICE_ID = 1000
        const val FOREGROUND_CHANNEL_ID = "promotion_service_channel"
        const val FOREGROUND_CHANNEL_NAME = "Servicio de Promociones"
        const val PROMOTION_CHANNEL_ID = "promotion_notifications"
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
        createNotificationChannels()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(FOREGROUND_SERVICE_ID, createForegroundNotification())
        startPromotionNotifications()
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        super.onDestroy()
        notificationJob?.cancel()
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            
            // Canal para el servicio foreground
            val serviceChannel = NotificationChannel(
                FOREGROUND_CHANNEL_ID,
                FOREGROUND_CHANNEL_NAME,
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Canal para el servicio de notificaciones de promociones"
                setShowBadge(false)
            }
            
            // Canal para las notificaciones de promociones
            val promotionChannel = NotificationChannel(
                PROMOTION_CHANNEL_ID,
                "Promociones IACC Airlines",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Notificaciones de nuevas promociones en vuelos"
                enableVibration(true)
                setShowBadge(true)
            }
            
            notificationManager.createNotificationChannel(serviceChannel)
            notificationManager.createNotificationChannel(promotionChannel)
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
            
            // Lista simple de promociones para testing
            val promotions = listOf(
                "BOG → MIA desde $450",
                "MDE → NYC desde $520",
                "CLO → LAX desde $480",
                "CTG → MIA desde $380",
                "BOG → MAD desde $650"
            )
            
            while (true) {
                try {
                    // Seleccionar una promoción aleatoria
                    val randomPromotion = promotions.random()
                    val title = "¡Nueva Promoción IACC Airlines!"
                    val message = "Vuelo $randomPromotion"
                    
                    sendPromotionNotification(title, message)
                    
                    println("Notificación #$notificationCount enviada: $message")
                    notificationCount++
                    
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

    private fun sendPromotionNotification(title: String, message: String) {
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        
        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(this, PROMOTION_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        try {
            notificationManager.notify(1001, notification)
        } catch (e: SecurityException) {
            e.printStackTrace()
        }
    }
}
