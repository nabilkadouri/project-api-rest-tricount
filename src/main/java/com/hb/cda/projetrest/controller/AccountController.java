package com.hb.cda.projetrest.controller;

import com.hb.cda.projetrest.business.AccountBusiness;
import com.hb.cda.projetrest.controller.dto.ParticipantRegisterRequestDTO;
import com.hb.cda.projetrest.controller.dto.mapper.ParticipantMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    private AccountBusiness accountBusiness;
    private ParticipantMapper mapper;

    public AccountController(AccountBusiness accountBusiness, ParticipantMapper mapper) {
        this.accountBusiness = accountBusiness;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String register(@Valid @RequestBody ParticipantRegisterRequestDTO dto){
        accountBusiness.register(mapper.convertToEntity(dto));
        return "Check your email, please";
    }

    @GetMapping("/validate/{token}")
    public String activate(@PathVariable String token) {
        accountBusiness.activateUser(token);
        return "Account activated, you can now login";
    }







}
