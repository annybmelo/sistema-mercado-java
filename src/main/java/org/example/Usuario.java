package org.example;

public class Usuario {
    private String nomeUsuario;
    private int telefone;
    private String email;
    private int id;
    private String senha;


    public Usuario (String nomeUsuario, int telefone, String email, int id, String senha){
        this.nomeUsuario = nomeUsuario;
        this.telefone = telefone;
        this.email = email;
        this.id = id;
        this.senha = senha;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public int getTelefone() {
        return telefone;
    }

    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

}
