package com.cadastro.cadastro.repository;

import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;

@Repository
public class CadastroRepository {

    private final JdbcTemplate jdbcTemplate;

    public CadastroRepository( JdbcTemplate jdbcTemplate){
    this.jdbcTemplate = jdbcTemplate; }


    public void salvar(String nomeSalvando, String emailSalvando, String senhaSalvando) {
    String sql = "INSERT INTO usuarios(nome,email,senha) VALUES (?,?,?)";
    jdbcTemplate.update(sql,nomeSalvando, emailSalvando, senhaSalvando );}


    public boolean jaExisteEmail(String EmailBuscando) {
    String sql = "SELECT COUNT(*) FROM usuarios WHERE email = ? ";
    Integer quantidade = jdbcTemplate.queryForObject(sql, Integer.class, EmailBuscando);
    return quantidade > 0; }

    public boolean ConferirSenha(String EmailBuscando, String VerificarSenha) {
    String sql = "SELECT COUNT(*) FROM usuarios WHERE email = ? AND senha = ? ";
    Integer quantidade = jdbcTemplate.queryForObject(sql, Integer.class, EmailBuscando,VerificarSenha);
    return quantidade > 0;
    }

}
