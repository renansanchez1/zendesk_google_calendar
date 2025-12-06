package com.example.zendesk_calendar.controller;

import com.example.zendesk_calendar.dto.MeetingDTO;
import com.example.zendesk_calendar.service.GoogleCalendarService;
import com.example.zendesk_calendar.service.TokenService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/meeting")
public class MeetingController {

    private final TokenService tokenService;
    private final GoogleCalendarService calendarService;

    public MeetingController(TokenService tokenService, GoogleCalendarService calendarService) {
        this.tokenService = tokenService;
        this.calendarService = calendarService;
    }

    @GetMapping("/auth")
    public String auth() {
        return "Abra o link no navegador para autorizar: <URL do Google OAuth>";
    }

    @GetMapping("/callback")
    public String callback(@RequestParam String code) throws Exception {
        tokenService.saveAuthorizationCode(code);
        return "Google conectado com sucesso!";
    }

    @PostMapping("/create")
    public String create(@RequestBody MeetingDTO dto) throws Exception {
        return calendarService.createMeeting(dto);
    }
}

