package com.hb.cda.projetrest.business.impl;

import com.hb.cda.projetrest.business.AccountBusiness;
import com.hb.cda.projetrest.business.exception.ParticipantAlreadyExistsException;
import com.hb.cda.projetrest.controller.dto.ParticipantRegisterRequestDTO;
import com.hb.cda.projetrest.controller.dto.ParticipantResponseDTO;
import com.hb.cda.projetrest.model.Participant;
import com.hb.cda.projetrest.repository.ParticipantRepository;
import com.hb.cda.projetrest.repository.RefreshTokenRepository;
import com.hb.cda.projetrest.security.jwt.JwtUtil;
import com.hb.cda.projetrest.service.MailService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class AccountBusinessImpl implements AccountBusiness {


    private ParticipantRepository participantRepository;
    private PasswordEncoder encoder;
    private MailService mailService;
    private JwtUtil jwtUtil;
    private RefreshTokenRepository refreshTokenRepository;

    public AccountBusinessImpl(ParticipantRepository participantRepository, PasswordEncoder encoder, MailService mailService, JwtUtil jwtUtil, RefreshTokenRepository refreshTokenRepository) {
        this.participantRepository = participantRepository;
        this.encoder = encoder;
        this.mailService = mailService;
        this.jwtUtil = jwtUtil;
        this.refreshTokenRepository = refreshTokenRepository;
    }

    @Override
    public Participant register(Participant participant) {
        // Si le participant existe déja
        if(participantRepository.findByEmail(participant.getEmail()).isPresent()) {
            throw  new ParticipantAlreadyExistsException();
        }
        String hashed = encoder.encode(participant.getPassword());
        participant.setPassword(hashed);
        participant.setName(participant.getName());
        participantRepository.save(participant);

        String token = jwtUtil.generateToken(participant, Instant.now().plus(7, ChronoUnit.DAYS));
        mailService.sendEmailValidation(participant, token);

        return participant;
    }

    @Override
    public void activateUser(String token) {
        Participant participant = (Participant)jwtUtil.validateToken(token);
        participantRepository.save(participant);
    }
}
