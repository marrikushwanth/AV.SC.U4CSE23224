package com.example.loggingmiddleware.service;

import com.example.loggingmiddleware.model.AuthRequest;
import com.example.loggingmiddleware.model.AuthResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AuthService {

    @Autowired
    private RestTemplate restTemplate;

    public String getToken() {

        String url = "http://20.244.56.144/evaluation-service/auth";

        AuthRequest request = new AuthRequest(
                "marrikushwanth@gmail.com",
                "marri kushwanth",
                "av.sc.u4cse23224",
                "PTBMmQ",
                "63608af8-e33b-4cf0-a2ea-9bbdbbfe81f6",
                "qZXKEgqTYmnzHDTP"
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<AuthRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<AuthResponse> response =
                restTemplate.postForEntity(
                        url,
                        entity,
                        AuthResponse.class
                );

        return response.getBody().getAccess_token();
    }
}