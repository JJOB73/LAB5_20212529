package com.example.lab5_20212529.Models;

import java.io.Serializable;
import java.util.Calendar;

public class Course implements Serializable {
    private String name;
    private String category;
    private String frequency;
    private Calendar nextSession;
    private String id;

    public Course() {
        this.id = String.valueOf(System.currentTimeMillis());
    }

    public Course(String name, String category, String frequency, Calendar nextSession) {
        this();
        this.name = name;
        this.category = category;
        this.frequency = frequency;
        this.nextSession = nextSession;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    public Calendar getNextSession() {
        return nextSession;
    }

    public void setNextSession(Calendar nextSession) {
        this.nextSession = nextSession;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFormattedNextSession() {
        if (nextSession != null) {
            return String.format("%02d/%02d/%04d %02d:%02d",
                    nextSession.get(Calendar.DAY_OF_MONTH),
                    nextSession.get(Calendar.MONTH) + 1,
                    nextSession.get(Calendar.YEAR),
                    nextSession.get(Calendar.HOUR_OF_DAY),
                    nextSession.get(Calendar.MINUTE));
        }
        return "No programada";
    }
}
