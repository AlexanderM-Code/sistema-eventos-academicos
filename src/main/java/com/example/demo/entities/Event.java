package com.example.demo.entities;

import java.time.LocalDate;

public class Event {
    private String name;
    private LocalDate date;
    private int duration;
    private String modality;

    public Event(String name, LocalDate date, int duration, String modality) {
        this.name = name;
        this.date = date;
        this.duration = duration;
        this.modality = modality;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getModality() {
        return modality;
    }

    public void setModality(String modality) {
        this.modality = modality;
    }
}
