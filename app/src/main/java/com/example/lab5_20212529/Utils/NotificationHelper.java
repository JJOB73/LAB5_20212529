package com.example.lab5_20212529.Utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.example.lab5_20212529.MainActivity;
import com.example.lab5_20212529.Models.Course;
import com.example.lab5_20212529.R;

public class NotificationHelper {
    private static final String CHANNEL_THEORETICAL = "theoretical_courses";
    private static final String CHANNEL_LABORATORY = "laboratory_courses";
    private static final String CHANNEL_ELECTIVE = "elective_courses";
    private static final String CHANNEL_OTHER = "other_courses";
    private static final String CHANNEL_MOTIVATIONAL = "motivational";

    private Context context;
    private NotificationManager notificationManager;

    public NotificationHelper(Context context) {
        this.context = context;
        this.notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        createNotificationChannels();
    }

    private void createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            // Canal para clases y exámenes
            NotificationChannel theoreticalChannel = new NotificationChannel(
                    CHANNEL_THEORETICAL,
                    "Teóricos",
                    NotificationManager.IMPORTANCE_HIGH
            );
            theoreticalChannel.setDescription("Notificaciones para clases y exámenes");
            theoreticalChannel.enableVibration(true);
            theoreticalChannel.setSound(null, null);
            notificationManager.createNotificationChannel(theoreticalChannel);

            // Canal para laboratorios y prácticas
            NotificationChannel laboratoryChannel = new NotificationChannel(
                    CHANNEL_LABORATORY,
                    "Laboratorios",
                    NotificationManager.IMPORTANCE_HIGH
            );
            laboratoryChannel.setDescription("Notificaciones para laboratorios y prácticas");
            laboratoryChannel.enableVibration(true);
            laboratoryChannel.setSound(null, null);
            notificationManager.createNotificationChannel(laboratoryChannel);

            // Canal para electivos
            NotificationChannel electiveChannel = new NotificationChannel(
                    CHANNEL_ELECTIVE,
                    "Electivos",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            electiveChannel.setDescription("Notificaciones para cursos electivos");
            electiveChannel.enableVibration(false);
            electiveChannel.setSound(null, null);
            notificationManager.createNotificationChannel(electiveChannel);

            // Canal para otros
            NotificationChannel otherChannel = new NotificationChannel(
                    CHANNEL_OTHER,
                    "Otros",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            otherChannel.setDescription("Notificaciones para otros tipos de cursos");
            otherChannel.enableVibration(false);
            otherChannel.setSound(null, null);
            notificationManager.createNotificationChannel(otherChannel);

            // Canal para mensajes motivacionales
            NotificationChannel motivationalChannel = new NotificationChannel(
                    CHANNEL_MOTIVATIONAL,
                    "Mensajes Motivacionales",
                    NotificationManager.IMPORTANCE_LOW
            );
            motivationalChannel.setDescription("Mensajes motivacionales personalizados");
            motivationalChannel.enableVibration(false);
            notificationManager.createNotificationChannel(motivationalChannel);
        }
    }

    public void showCourseNotification(Course course) {
        String channelId = getChannelIdForCategory(course.getCategory());
        String action = getActionForCategory(course.getCategory());

        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, channelId)
                .setSmallIcon(getIconForCategory(course.getCategory()))
                .setContentTitle("Recordatorio de Estudio")
                .setContentText(course.getName() + " - " + action)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);

        notificationManager.notify(course.getId().hashCode(), builder.build());
    }

    public void showMotivationalNotification(String message) {
        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_MOTIVATIONAL)
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentTitle("¡Mensaje Motivacional!")
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);

        notificationManager.notify(999, builder.build());
    }

    private String getChannelIdForCategory(String category) {
        switch (category.toLowerCase()) {
            case "laboratorio":
            case "practica calificada":
            case "practica dirigida":
                return CHANNEL_LABORATORY;
            case "clase":
            case "examen":
                return CHANNEL_THEORETICAL;
            default:
                return CHANNEL_OTHER;
        }
    }

    private String getActionForCategory(String category) {
        switch (category.toLowerCase()) {
            case "laboratorio":
                return "Completar práctica de laboratorio";
            case "clase":
                return "Revisar apuntes y material de estudio";
            case "examen":
                return "Prepararse para el examen";
            case "practica calificada":
                return "Completar práctica calificada";
            case "practica dirigida":
                return "Realizar práctica dirigida";
            default:
                return "Continuar con el estudio";
        }
    }

    private int getIconForCategory(String category) {
        switch (category.toLowerCase()) {
            case "laboratorio":
                return android.R.drawable.ic_menu_manage;
            case "clase":
                return android.R.drawable.ic_menu_edit;
            case "examen":
                return android.R.drawable.ic_menu_edit;
            case "practica calificada":
                return android.R.drawable.ic_menu_manage;
            case "practica dirigida":
                return android.R.drawable.ic_menu_manage;
            default:
                return android.R.drawable.ic_menu_help;
        }
    }
}
