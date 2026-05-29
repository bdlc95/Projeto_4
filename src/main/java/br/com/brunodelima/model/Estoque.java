package br.com.brunodelima.model;

import jakarta.persistence.*;

@Entity
@Table(name = "estoque")
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "produto_id", nullable = false, unique = true)
    private Produto produto;

    @Column(name = "quantidade", nullable = false)
    private int quantidade;

    public Estoque() {}

    public Estoque(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Long getId()           { return id; }
    public Produto getProduto()   { return produto; }
    public int getQuantidade()    { return quantidade; }

    @Override
    public String toString() {
        return "Estoque{produto='" + produto.getNome() +
                "', marca='" + produto.getMarca() +
                "', quantidade=" + quantidade + "}";
    }
}