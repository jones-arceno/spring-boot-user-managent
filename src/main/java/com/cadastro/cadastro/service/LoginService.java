package com.cadastro.cadastro.service;

import com.cadastro.cadastro.dtos.LoginDto;
import com.cadastro.cadastro.repository.CadastroRepository;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

private CadastroRepository cadastroRepository;
public LoginService( CadastroRepository cadastroRepository){
    this.cadastroRepository = cadastroRepository;
}

 public void login(LoginDto LoginDto){

     String email = LoginDto.getEmail();
     String senha = LoginDto.getSenha();

     if ( cadastroRepository.jaExisteEmail(email)){
        cadastroRepository.ConferirSenha(email,senha);
        return;
     }



 }



}
