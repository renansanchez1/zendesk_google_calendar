package com.example.zendesk_calendar.service;


import com.example.zendesk_calendar.dto.MeetingDTO;
import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.calendar.Calendar;
import com.google.api.services.calendar.model.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoogleCalendarService {

    private final TokenService tokenService;

    public GoogleCalendarService(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    public String createMeeting(MeetingDTO dto) throws Exception {

        Credential credential = tokenService.getCredentials();

        Calendar service = new Calendar.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                credential
        ).setApplicationName("Zendesk Integration")
                .build();

        Event event = new Event()
                .setSummary(dto.getTitle())
                .setDescription(dto.getDescription());

        EventDateTime start = new EventDateTime()
                .setDateTime(new com.google.api.client.util.DateTime(dto.getStartTime()));

        EventDateTime end = new EventDateTime()
                .setDateTime(new com.google.api.client.util.DateTime(dto.getEndTime()));

        event.setStart(start);
        event.setEnd(end);

        // Participantes
        List<EventAttendee> attendees = dto.getParticipants().stream()
                .map(email -> new EventAttendee().setEmail(email))
                .toList();

        event.setAttendees(attendees);

        Event created = service.events().insert("primary", event)
                .setConferenceDataVersion(1)
                .execute();

        // Google Meet link
        if (created.getConferenceData() != null &&
                created.getConferenceData().getEntryPoints() != null &&
                !created.getConferenceData().getEntryPoints().isEmpty()) {

            return created.getConferenceData().getEntryPoints().get(0).getUri();
        }

        return "NO_LINK_GENERATED";
    }
}

