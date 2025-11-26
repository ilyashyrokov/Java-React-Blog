package com.ilya.mitsoBlog.controller;

import com.ilya.mitsoBlog.model.JwtRequest;
import com.ilya.mitsoBlog.model.User;
import com.ilya.mitsoBlog.model.UserResponse;
import com.ilya.mitsoBlog.service.UserAuthorizationService;
import com.ilya.mitsoBlog.util.JwtTokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;

    private final JwtTokenUtil jwtTokenUtil;

    private final UserAuthorizationService userDetailsService;

    @Autowired
    public AuthController(AuthenticationManager authenticationManager,
                          JwtTokenUtil jwtTokenUtil,
                          UserAuthorizationService userDetailsService) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenUtil = jwtTokenUtil;
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@RequestBody JwtRequest jwtRequest) throws Exception {
        System.out.println("Логин");
        authenticate(jwtRequest.getUsername(), jwtRequest.getPassword());

        final User userDetails = userDetailsService
                .loadUserByUsername(jwtRequest.getUsername());

        final String token = jwtTokenUtil.generateToken(userDetails, userDetails.getId());

        final UserResponse userResponse = new UserResponse(
                userDetails.getId(),
                userDetails.getUsername(),
                userDetails.getRole(),
                token
        );

        return ResponseEntity.ok(userResponse);
    }

    private void authenticate(String username, String password) throws Exception {
        try {
            System.out.println("Проверка авторизации");
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );
        } catch (DisabledException e) {
            throw new Exception("Пользователь отключен", e);
        } catch (BadCredentialsException e) {
            throw new Exception("Неверные учетные данные", e);
        }
    }
}