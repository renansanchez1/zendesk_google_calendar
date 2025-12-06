package com.example.zendesk_calendar.dto;

import java.util.ArrayList;
import java.util.List;

public class MeetingDTO {

    private String title;
    private String description;
    private String startTime; // ISO-8601
    private String endTime;   // ISO-8601
    private List<String> participants = new ArrayList<>(); // Inicializa com uma lista vazia

    public MeetingDTO() { }

    public MeetingDTO(String title, String description, String startTime, String endTime, List<String> participants) {
        this.title = title;
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.participants = participants;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public List<String> getParticipants() {
        return participants;
    }

    public void setParticipants(List<String> participants) {
        this.participants = participants;
    }
}
