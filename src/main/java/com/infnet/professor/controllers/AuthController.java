package com.infnet.professor.controllers;

import com.infnet.professor.requests.AuthRequest;
import com.infnet.professor.responses.AuthResponse;
import com.infnet.professor.responses.ResponseBase;
import com.infnet.professor.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ResponseBase<AuthResponse>> login(@RequestBody @Valid AuthRequest authRequest) {
        AuthResponse response = authService.login(authRequest);
        return ResponseEntity.ok(new ResponseBase<>(response, "Login bem-sucedido!"));
    }
}