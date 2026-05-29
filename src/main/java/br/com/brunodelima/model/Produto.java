package br.com.brunodelima.model;

import jakarta.persistence.*;

@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "preco", nullable = false)
    private Double preco;

    @Column(name = "marca")
    private String marca;

    public Produto() {}

    public Produto(String nome, Double preco, String marca) {
        this.nome = nome;
        this.preco = preco;
        this.marca = marca;
    }

    public Long getId()      { return id; }
    public String getNome()  { return nome; }
    public Double getPreco() { return preco; }
    public String getMarca() { return marca; }

    @Override
    public String toString() {
        return "Produto{nome='" + nome + "', preco=" + preco + ", marca='" + marca + "'}";
    }
}