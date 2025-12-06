package com.example.zendesk_calendar.service;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.auth.oauth2.TokenResponse;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import org.springframework.stereotype.Service;

@Service
public class TokenService {

    private final GoogleAuthorizationCodeFlow flow;

    private Credential storedCredential;

    public TokenService(GoogleAuthorizationCodeFlow flow) {
        this.flow = flow;
    }

    public void saveAuthorizationCode(String code) throws Exception {

        TokenResponse tokenResponse = flow.newTokenRequest(code)
                .setRedirectUri("http://localhost:8080/auth/callback")
                .execute();

        storedCredential = flow.createAndStoreCredential(tokenResponse, null);
    }

    public Credential getCredentials() {
        return storedCredential;
    }
}
