package br.com.brunodelima.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "cpf", unique = true, nullable = false)
    private String cpf;

    @Column(name = "email")
    private String email;

    @Column(name = "telefone")
    private String telefone;

    public Cliente() {}

    public Cliente(String nome, String cpf, String email, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
    }

    public Long getId()         { return id; }
    public String getNome()     { return nome; }
    public String getCpf()      { return cpf; }
    public String getEmail()    { return email; }
    public String getTelefone() { return telefone; }

    @Override
    public String toString() {
        return "Cliente{nome='" + nome + "', cpf='" + cpf +
                "', email='" + email + "', telefone='" + telefone + "'}";
    }
}