package com.Cliente;

public class Cliente {

    private int id;
    private String nome;
    private String email;

    public Cliente(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String gerarXml() {

        return "<cliente>\n" +
                "    <id>" + id + "</id>\n" +
                "    <nome>" + nome + "</nome>\n" +
                "    <email>" + email + "</email>\n" +
                "</cliente>";
    }
}