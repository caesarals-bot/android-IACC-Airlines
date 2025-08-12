package com.ideasprojects.caesar_londono_20250809.notification

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PromotionAlarmManager @Inject constructor() {

    companion object {
        private const val ALARM_REQUEST_CODE = 1000
        private const val NOTIFICATION_INTERVAL_MS = 120_000L // 120 segundos
    }

    fun startPeriodicNotifications(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, PromotionAlarmReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            ALARM_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Cancelar alarmas previas
        alarmManager.cancel(pendingIntent)

        // Enviar notificación inmediata para testing
        sendImmediateNotification(context)

        // Configurar alarma periódica más robusta
        val triggerTime = System.currentTimeMillis() + NOTIFICATION_INTERVAL_MS

        try {
            // Intentar diferentes métodos según la versión de Android
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                // Para Android 6.0+ - Usar setRepeating que es más confiable para intervalos regulares
                alarmManager.setRepeating(
                    AlarmManager.RTC_WAKEUP,
                    triggerTime,
                    NOTIFICATION_INTERVAL_MS,
                    pendingIntent
                )
                println("Alarma periódica configurada con setRepeating para Android 6.0+")
            } else {
                // Para versiones anteriores
                alarmManager.setRepeating(
                    AlarmManager.RTC_WAKEUP,
                    triggerTime,
                    NOTIFICATION_INTERVAL_MS,
                    pendingIntent
                )
                println("Alarma periódica configurada con setRepeating para Android <6.0")
            }
            
            println("Alarma de promoción configurada para: ${java.util.Date(triggerTime)}")
            println("Intervalo: cada ${NOTIFICATION_INTERVAL_MS / 1000} segundos")
            
        } catch (e: Exception) {
            e.printStackTrace()
            println("Error configurando alarma: ${e.message}")
        }
    }

    private fun sendImmediateNotification(context: Context) {
        // Enviar notificación inmediata para confirmar que el sistema funciona
        val intent = Intent(context, PromotionAlarmReceiver::class.java)
        intent.putExtra("immediate", true)
        context.sendBroadcast(intent)
        println("Notificación inmediata enviada para testing")
    }

    fun stopPeriodicNotifications(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, PromotionAlarmReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            ALARM_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        alarmManager.cancel(pendingIntent)
        println("Alarmas de promoción detenidas")
    }

    // Método simplificado - ya no necesitamos reprogramación manual con setRepeating
    fun scheduleNextAlarm(context: Context) {
        println("scheduleNextAlarm llamado - no es necesario con setRepeating")
        // Con setRepeating, las alarmas se repiten automáticamente
        // Pero podemos usar este método como fallback si es necesario
    }
}
