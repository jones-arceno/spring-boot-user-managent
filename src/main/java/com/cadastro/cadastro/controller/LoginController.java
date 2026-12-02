package com.cadastro.cadastro.controller;

import com.cadastro.cadastro.dtos.LoginDto;
import com.cadastro.cadastro.service.LoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    private LoginService loginService;
    public LoginController( LoginService loginServiceService){
        this.loginService = loginService;
    }

 @PostMapping("/login")
 public ResponseEntity<Void> login(@RequestBody LoginDto LoginDto){

        loginService.login(LoginDto);

     return ResponseEntity.status(200).build();
 }




}
