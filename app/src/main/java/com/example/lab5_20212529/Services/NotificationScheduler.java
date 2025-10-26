package com.example.lab5_20212529.Services;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

import com.example.lab5_20212529.Models.Course;
import com.example.lab5_20212529.Receivers.CourseNotificationReceiver;

import java.util.Calendar;
import java.util.List;

public class NotificationScheduler {

    public static void scheduleCourseNotifications(Context context, List<Course> courses) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);

        for (Course course : courses) {
            scheduleCourseNotification(context, course, alarmManager);
        }
    }

    public static void scheduleCourseNotification(Context context, Course course, AlarmManager alarmManager) {
        // Cancelar notificaciones anteriores para este curso
        cancelCourseNotification(context, course.getId());
        
        Intent intent = new Intent(context, CourseNotificationReceiver.class);
        intent.putExtra("course", course);
        
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context, 
                course.getId().hashCode(), 
                intent, 
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        // Programar notificación para la próxima sesión
        long triggerTime = course.getNextSession().getTimeInMillis();
        
        // Verificar que la hora no sea en el pasado
        long currentTime = System.currentTimeMillis();
        if (triggerTime <= currentTime) {
            // Si la hora ya pasó, programar para 1 minuto después
            triggerTime = currentTime + 60000; // 1 minuto
        }
        
        // Programar notificación - usar método compatible
        try {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
                alarmManager.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        triggerTime,
                        pendingIntent
                );
            } else {
                alarmManager.setExact(
                        AlarmManager.RTC_WAKEUP,
                        triggerTime,
                        pendingIntent
                );
            }
        } catch (SecurityException e) {
            Log.e("NotificationScheduler", "No se puede programar notificación exacta, usando método alternativo", e);
            // Fallback: usar set() en lugar de setExact()
            alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    triggerTime,
                    pendingIntent
            );
        }
        
        
        // Por ahora, solo programamos la notificación principal
        // Las notificaciones recurrentes se pueden agregar después
    }
    
    private static void scheduleRecurringNotifications(Context context, Course course, AlarmManager alarmManager) {
        String frequency = course.getFrequency();
        if (frequency == null || frequency.isEmpty()) return;
        
        // Parsear la frecuencia (ej: "2 horas" o "3 días")
        String[] parts = frequency.split(" ");
        if (parts.length != 2) return;
        
        try {
            int number = Integer.parseInt(parts[0]);
            String unit = parts[1].toLowerCase();
            
            long intervalMillis;
            if (unit.contains("hora")) {
                intervalMillis = number * 60 * 60 * 1000L; // Convertir a milisegundos
            } else if (unit.contains("día")) {
                intervalMillis = number * 24 * 60 * 60 * 1000L; // Convertir a milisegundos
            } else {
                return;
            }
            
            // Crear intent para notificaciones recurrentes
            Intent recurringIntent = new Intent(context, CourseNotificationReceiver.class);
            recurringIntent.putExtra("course", course);
            recurringIntent.putExtra("recurring", true);
            
            PendingIntent recurringPendingIntent = PendingIntent.getBroadcast(
                    context, 
                    course.getId().hashCode() + 1000, // ID diferente para recurrentes
                    recurringIntent, 
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );
            
            // Programar notificación recurrente con un delay inicial
            long initialDelay = course.getNextSession().getTimeInMillis() + intervalMillis;
            long currentTime = System.currentTimeMillis();
            if (initialDelay <= currentTime) {
                initialDelay = currentTime + intervalMillis;
            }
            
            alarmManager.setRepeating(
                    AlarmManager.RTC_WAKEUP,
                    initialDelay,
                    intervalMillis,
                    recurringPendingIntent
            );
            
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    public static void cancelCourseNotification(Context context, String courseId) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        
        // Cancelar notificación principal
        Intent intent = new Intent(context, CourseNotificationReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context, 
                courseId.hashCode(), 
                intent, 
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        alarmManager.cancel(pendingIntent);
        
        // Cancelar notificación recurrente
        Intent recurringIntent = new Intent(context, CourseNotificationReceiver.class);
        PendingIntent recurringPendingIntent = PendingIntent.getBroadcast(
                context, 
                courseId.hashCode() + 1000, 
                recurringIntent, 
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        alarmManager.cancel(recurringPendingIntent);
    }
    
}
