package com.collen.timeTrack.controller;

import com.collen.timeTrack.dto.AuthRequest;
import com.collen.timeTrack.dto.AuthResponse;
import com.collen.timeTrack.dto.UserDto;
import com.collen.timeTrack.entities.Member;
import com.collen.timeTrack.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest authRequest) {
        return authService.authenticate(authRequest);
    }

    @PostMapping("/register")
    public String login(@RequestBody UserDto member) {
        return authService.createUser(member);
    }
}