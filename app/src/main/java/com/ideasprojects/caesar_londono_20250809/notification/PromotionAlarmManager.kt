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

        // Configurar alarma periódica con mayor precisión
        val triggerTime = System.currentTimeMillis() + NOTIFICATION_INTERVAL_MS

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                // Para Android 6.0+ usar setExactAndAllowWhileIdle para mayor precisión
                // Nota: setRepeating no es exacto en versiones modernas, así que programamos una sola vez
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    triggerTime,
                    pendingIntent
                )
            } else {
                alarmManager.setExact(
                    AlarmManager.RTC_WAKEUP,
                    triggerTime,
                    pendingIntent
                )
            }
            println("Alarma de promoción configurada para: ${java.util.Date(triggerTime)}")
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

    // Método para reprogramar la siguiente alarma (llamado desde el receiver)
    fun scheduleNextAlarm(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, PromotionAlarmReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            ALARM_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val nextTriggerTime = System.currentTimeMillis() + NOTIFICATION_INTERVAL_MS

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    nextTriggerTime,
                    pendingIntent
                )
            } else {
                alarmManager.setExact(
                    AlarmManager.RTC_WAKEUP,
                    nextTriggerTime,
                    pendingIntent
                )
            }
            println("Siguiente alarma programada para: ${java.util.Date(nextTriggerTime)}")
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
