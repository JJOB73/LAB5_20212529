package com.example.lab5_20212529.Receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

import com.example.lab5_20212529.Models.Course;
import com.example.lab5_20212529.Utils.NotificationHelper;

public class CourseNotificationReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.hasExtra("course")) {
            Course course = (Course) intent.getSerializableExtra("course");
            if (course != null) {
                NotificationHelper notificationHelper = new NotificationHelper(context);
                notificationHelper.showCourseNotification(course);
            }
        }
    }
}
