package com.cadastro.cadastro.service;

import com.cadastro.cadastro.exceptions.EmailJaCadastradoException;
import com.cadastro.cadastro.dtos.CadastroDto;
import com.cadastro.cadastro.repository.CadastroRepository;
import org.springframework.stereotype.Service;

@Service
public class CadastroService {

private CadastroRepository cadastroRepository;

public CadastroService( CadastroRepository cadastroRepository){
    this.cadastroRepository = cadastroRepository;
}

public String cadastrar(CadastroDto cadastroDto) {

    String nome = cadastroDto.getNome();
    String email = cadastroDto.getEmail();
    String senha = cadastroDto.getSenha();

    if(cadastroRepository.jaExisteEmail(email)){
        throw new EmailJaCadastradoException("Email ja cadastrado");
    }

    cadastroRepository.salvar(nome,email,senha);

    return "Cadastro efetuado com sucesso!";

}





}
