package com.hb.cda.projetrest.service.impl;

import com.hb.cda.projetrest.controller.dto.LoginCredentialsDTO;
import com.hb.cda.projetrest.controller.dto.LoginResponseDTO;
import com.hb.cda.projetrest.controller.dto.mapper.ParticipantMapper;
import com.hb.cda.projetrest.model.Participant;
import com.hb.cda.projetrest.model.RefreshToken;
import com.hb.cda.projetrest.repository.ParticipantRepository;
import com.hb.cda.projetrest.repository.RefreshTokenRepository;
import com.hb.cda.projetrest.security.jwt.JwtUtil;
import com.hb.cda.projetrest.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class AuthServiceImpl implements AuthService {

    private AuthenticationManager authManager;
    private JwtUtil jwtUtil;
    private ParticipantMapper mapper;
    private RefreshTokenRepository tokenRepository;
    private ParticipantRepository participantRepository;

    public AuthServiceImpl(AuthenticationManager authManager, JwtUtil jwtUtil, ParticipantMapper mapper, RefreshTokenRepository tokenRepository, ParticipantRepository participantRepository) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.mapper = mapper;
        this.tokenRepository = tokenRepository;
        this.participantRepository = participantRepository;
    }

    @Override
    public LoginResponseDTO login(LoginCredentialsDTO credentials) {
        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                credentials.getEmail(),
                credentials.getPassword()));
        Participant participant = (Participant) authentication.getPrincipal();
        String token = jwtUtil.generateToken(participant);
        return new LoginResponseDTO(token, mapper.convertToSimpleDTO(participant));
    }

    @Override
    public String generateRefreshToken(String participantId) {
        RefreshToken refreshToken = new RefreshToken();
        Participant participant =  participantRepository.findById(participantId)
                .orElseThrow();
        refreshToken.setParticipant(participant);
        refreshToken.setExpiredAt(LocalDateTime.now().plus(30, ChronoUnit.DAYS));
        tokenRepository.save(refreshToken);

        return refreshToken.getId();
    }

    @Override
    public TokenPair validateRefreshToken(String token) {
        RefreshToken refreshToken = tokenRepository.findById(token)
                .orElseThrow();
        if(refreshToken.isExpired()) {
            throw new RuntimeException("Refresh token expired");
        }

        Participant participant = refreshToken.getParticipant();
        tokenRepository.delete(refreshToken);
        String newToken = generateRefreshToken(participant.getId());
        String jwt = jwtUtil.generateToken(participant);

        return new TokenPair(newToken, jwt);
    }
}
