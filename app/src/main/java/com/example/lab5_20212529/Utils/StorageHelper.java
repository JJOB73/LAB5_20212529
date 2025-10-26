package com.example.lab5_20212529.Utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.lab5_20212529.Models.Course;
import com.example.lab5_20212529.Services.NotificationScheduler;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class StorageHelper {
    private static final String PREFS_NAME = "StudyManagerPrefs";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_MOTIVATIONAL_MESSAGE = "motivational_message";
    private static final String KEY_NOTIFICATION_HOURS = "notification_hours";
    private static final String KEY_COURSES = "courses";
    private static final String KEY_PROFILE_IMAGE = "profile_image_path";

    private SharedPreferences sharedPreferences;
    private Gson gson;
    private Context context;

    public StorageHelper(Context context) {
        this.context = context;
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    // User preferences
    public void saveUserName(String name) {
        sharedPreferences.edit().putString(KEY_USER_NAME, name).apply();
    }

    public String getUserName() {
        return sharedPreferences.getString(KEY_USER_NAME, "Usuario");
    }

    public void saveMotivationalMessage(String message) {
        sharedPreferences.edit().putString(KEY_MOTIVATIONAL_MESSAGE, message).apply();
    }

    public String getMotivationalMessage() {
        return sharedPreferences.getString(KEY_MOTIVATIONAL_MESSAGE, "¡Hoy es un gran día para estudiar!");
    }

    public void saveNotificationHours(int hours) {
        sharedPreferences.edit().putInt(KEY_NOTIFICATION_HOURS, hours).apply();
    }

    public int getNotificationHours() {
        return sharedPreferences.getInt(KEY_NOTIFICATION_HOURS, 24);
    }

    public void saveProfileImagePath(String path) {
        sharedPreferences.edit().putString(KEY_PROFILE_IMAGE, path).apply();
    }

    public String getProfileImagePath() {
        return sharedPreferences.getString(KEY_PROFILE_IMAGE, null);
    }

    // Courses management
    public void saveCourses(List<Course> courses) {
        try {
            String coursesJson = gson.toJson(courses);
            sharedPreferences.edit().putString(KEY_COURSES, coursesJson).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Course> getCourses() {
        try {
            String coursesJson = sharedPreferences.getString(KEY_COURSES, null);
            if (coursesJson == null) {
                return new ArrayList<>();
            }
            Type listType = new TypeToken<List<Course>>(){}.getType();
            return gson.fromJson(coursesJson, listType);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void addCourse(Course course) {
        try {
            List<Course> courses = getCourses();
            courses.add(course);
            saveCourses(courses);
            NotificationScheduler.scheduleCourseNotifications(context, courses);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeCourse(String courseId) {
        List<Course> courses = getCourses();
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(courseId)) {
                NotificationScheduler.cancelCourseNotification(context, courseId);
                courses.remove(i);
                break;
            }
        }
        saveCourses(courses);
    }

    public void updateCourse(Course updatedCourse) {
        List<Course> courses = getCourses();
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(updatedCourse.getId())) {
                courses.set(i, updatedCourse);
                break;
            }
        }
        saveCourses(courses);
        NotificationScheduler.scheduleCourseNotifications(context, courses);
    }
}
