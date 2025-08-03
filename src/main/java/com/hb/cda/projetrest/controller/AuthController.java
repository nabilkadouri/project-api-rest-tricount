package com.hb.cda.projetrest.controller;

import com.hb.cda.projetrest.controller.dto.LoginCredentialsDTO;
import com.hb.cda.projetrest.controller.dto.LoginResponseDTO;
import com.hb.cda.projetrest.model.Participant;
import com.hb.cda.projetrest.service.AuthService;
import com.hb.cda.projetrest.service.impl.TokenPair;
import jakarta.validation.Valid;
import org.apache.tomcat.util.http.SameSiteCookies;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/api/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginCredentialsDTO credentials) {
        LoginResponseDTO responseDTO = authService.login(credentials);
        String refreshToken = authService.generateRefreshToken(responseDTO.getParticipant().getId());
        ResponseCookie refreshCookie = generateCookie(refreshToken);
        return ResponseEntity
                .ok()
                .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
                .body(responseDTO);
    }

    @PostMapping("/api/refresh-token")
    public ResponseEntity<String> refreshToken(@CookieValue(name = "refresh-token") String token) {
        try {

            TokenPair tokens = authService.validateRefreshToken(token);
            ResponseCookie refreshCookie = generateCookie(tokens.getRefreshToken());
            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
                    .body(tokens.getJwt());

        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Invalid refresh token");
        }

    }

    @GetMapping("/api/protected")
    public String protec(@AuthenticationPrincipal Participant participant) {
        System.out.println("hola");
        return participant.getEmail();
    }



    private ResponseCookie generateCookie(String refreshToken) {
        ResponseCookie refreshCookie = ResponseCookie.from("refresh-token", refreshToken)
                .httpOnly(true)
                .secure(false)//faudrait plutôt mettre à true pour qu'il ne soit envoyé qu'en HTTPS, mais le temps du dev on le met à false
                .sameSite(SameSiteCookies.NONE.toString())
                .path("/api/refresh-token")
                .build()
                ;
        return refreshCookie;
    }

}
