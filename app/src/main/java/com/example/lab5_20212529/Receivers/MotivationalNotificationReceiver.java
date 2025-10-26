package com.example.lab5_20212529.Receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.example.lab5_20212529.Utils.NotificationHelper;
import com.example.lab5_20212529.Utils.StorageHelper;

public class MotivationalNotificationReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        StorageHelper storageHelper = new StorageHelper(context);
        String motivationalMessage = storageHelper.getMotivationalMessage();
        
        NotificationHelper notificationHelper = new NotificationHelper(context);
        notificationHelper.showMotivationalNotification(motivationalMessage);
    }
}
