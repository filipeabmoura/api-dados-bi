package br.com.poc.api_dados_bi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/ping-db")
    public String pingDb() {
        try {
            String result = jdbcTemplate.queryForObject("SELECT TOP 1 name FROM sys.databases", String.class);
            return "Conectado ao SQL Server! Banco encontrado: " + result;
        } catch (Exception e) {
            return "ERRO ao conectar: " + e.getMessage();
        }
    }
}
