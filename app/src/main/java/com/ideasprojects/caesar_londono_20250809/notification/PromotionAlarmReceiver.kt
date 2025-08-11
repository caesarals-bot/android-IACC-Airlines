package com.ideasprojects.caesar_londono_20250809.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.ideasprojects.caesar_londono_20250809.MainActivity
import com.ideasprojects.caesar_londono_20250809.R

class PromotionAlarmReceiver : BroadcastReceiver() {

    companion object {
        const val CHANNEL_ID = "promotion_notifications"
        const val CHANNEL_NAME = "Promociones IACC Airlines"
        const val NOTIFICATION_ID = 1001
    }

    override fun onReceive(context: Context, intent: Intent) {
        println("PromotionAlarmReceiver: onReceive llamado")
        
        createNotificationChannel(context)
        
        val isImmediate = intent.getBooleanExtra("immediate", false)
        if (isImmediate) {
            sendTestNotification(context)
        } else {
            sendPromotionNotification(context)
            // Reprogramar la siguiente alarma para mantener el ciclo
            scheduleNextAlarm(context)
        }
    }

    private fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Notificaciones de nuevas promociones en vuelos"
                enableVibration(true)
                setShowBadge(true)
            }
            
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun sendTestNotification(context: Context) {
        val title = "✅ Sistema de Notificaciones Activado"
        val message = "Las notificaciones de promociones están funcionando. Próxima notificación en 2 minutos."
        
        sendNotification(context, title, message)
        println("Notificación de prueba enviada")
    }

    private fun sendPromotionNotification(context: Context) {
        // Lista simple de promociones
        val promotions = listOf(
            "BOG → MIA desde $450",
            "MDE → NYC desde $520", 
            "CLO → LAX desde $480",
            "CTG → MIA desde $380",
            "BOG → MAD desde $650"
        )

        val randomPromotion = promotions.random()
        val title = "¡Nueva Promoción IACC Airlines!"
        val message = "Vuelo $randomPromotion"

        sendNotification(context, title, message)
        println("Notificación de promoción enviada: $message")
    }

    private fun sendNotification(context: Context, title: String, message: String) {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        try {
            notificationManager.notify(NOTIFICATION_ID, notification)
        } catch (e: SecurityException) {
            e.printStackTrace()
            println("Error enviando notificación: ${e.message}")
        }
    }

    private fun scheduleNextAlarm(context: Context) {
        try {
            val alarmManager = PromotionAlarmManager()
            alarmManager.scheduleNextAlarm(context)
        } catch (e: Exception) {
            e.printStackTrace()
            println("Error reprogramando alarma: ${e.message}")
        }
    }
}
