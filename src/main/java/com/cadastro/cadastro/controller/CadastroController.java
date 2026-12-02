package com.cadastro.cadastro.controller;
import com.cadastro.cadastro.dtos.CadastroDto;
import com.cadastro.cadastro.service.CadastroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CadastroController {

    private CadastroService cadastroService;

    public CadastroController( CadastroService cadastroService){
        this.cadastroService = cadastroService;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> cadastrar (@RequestBody CadastroDto cadastroDto){

        cadastroService.cadastrar(cadastroDto);

    return ResponseEntity.status(201).build();
     }

}
