package com.example.lab5_20212529;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab5_20212529.Receivers.MotivationalNotificationReceiver;
import com.example.lab5_20212529.Utils.StorageHelper;
import com.google.android.material.slider.Slider;
import com.google.android.material.textfield.TextInputEditText;

public class SettingsActivity extends AppCompatActivity {

    private TextInputEditText etUserName, etMotivationalMessage;
    private Slider sliderNotificationHours;
    private TextView tvNotificationHours;
    private StorageHelper storageHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        initViews();
        initStorage();
        loadSettings();
        setupClickListeners();
    }

    private void initViews() {
        etUserName = findViewById(R.id.etUserName);
        etMotivationalMessage = findViewById(R.id.etMotivationalMessage);
        sliderNotificationHours = findViewById(R.id.sliderNotificationHours);
        tvNotificationHours = findViewById(R.id.tvNotificationHours);
    }

    private void initStorage() {
        storageHelper = new StorageHelper(this);
    }

    private void loadSettings() {
        etUserName.setText(storageHelper.getUserName());
        etMotivationalMessage.setText(storageHelper.getMotivationalMessage());
        
        int notificationHours = storageHelper.getNotificationHours();
        sliderNotificationHours.setValue(notificationHours);
        updateNotificationHoursText(notificationHours);
    }

    private void setupClickListeners() {
        sliderNotificationHours.addOnChangeListener((slider, value, fromUser) -> {
            updateNotificationHoursText((int) value);
        });

        findViewById(R.id.btnSaveSettings).setOnClickListener(v -> saveSettings());
    }

    private void updateNotificationHoursText(int hours) {
        if (hours == 1) {
            tvNotificationHours.setText("1 hora");
        } else if (hours < 24) {
            tvNotificationHours.setText(hours + " horas");
        } else if (hours == 24) {
            tvNotificationHours.setText("1 día");
        } else {
            int days = hours / 24;
            tvNotificationHours.setText(days + " días");
        }
    }

    private void saveSettings() {
        String userName = etUserName.getText().toString().trim();
        String motivationalMessage = etMotivationalMessage.getText().toString().trim();
        int notificationHours = (int) sliderNotificationHours.getValue();

        if (userName.isEmpty()) {
            etUserName.setError("El nombre de usuario es obligatorio");
            return;
        }

        if (motivationalMessage.isEmpty()) {
            etMotivationalMessage.setError("El mensaje motivacional es obligatorio");
            return;
        }

        storageHelper.saveUserName(userName);
        storageHelper.saveMotivationalMessage(motivationalMessage);
        storageHelper.saveNotificationHours(notificationHours);

        // Programar notificación motivacional
        scheduleMotivationalNotification(notificationHours);

        Toast.makeText(this, "Configuración guardada exitosamente", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void scheduleMotivationalNotification(int hours) {
        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(this, MotivationalNotificationReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        // Cancelar notificación anterior si existe
        alarmManager.cancel(pendingIntent);

        // Programar nueva notificación
        long intervalMillis = hours * 60 * 60 * 1000L; // Convertir horas a milisegundos
        long triggerTime = System.currentTimeMillis() + intervalMillis;

        alarmManager.setRepeating(
                AlarmManager.RTC_WAKEUP,
                triggerTime,
                intervalMillis,
                pendingIntent
        );
    }
}
