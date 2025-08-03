package com.hb.cda.projetrest.service;

import com.hb.cda.projetrest.controller.dto.LoginCredentialsDTO;
import com.hb.cda.projetrest.controller.dto.LoginResponseDTO;
import com.hb.cda.projetrest.service.impl.TokenPair;

public interface AuthService {

    LoginResponseDTO login(LoginCredentialsDTO credentials);

    String generateRefreshToken(String participantId);

    TokenPair validateRefreshToken(String token);
}
