package com.hb.cda.projetrest.security;

import com.hb.cda.projetrest.repository.ParticipantRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ParticipantService implements UserDetailsService {

    private ParticipantRepository participantRepository;

    public ParticipantService(ParticipantRepository participantRepository) {
        this.participantRepository = participantRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return participantRepository
                .findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Participant not found"));
    }
}
