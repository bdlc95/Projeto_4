package br.com.brunodelima.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "nota_fiscal")
public class NotaFiscal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero", unique = true, nullable = false)
    private String numero;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinTable(
            name = "nota_fiscal_produto",
            joinColumns = @JoinColumn(name = "nota_fiscal_id"),
            inverseJoinColumns = @JoinColumn(name = "produto_id")
    )
    private List<Produto> produtos;

    public NotaFiscal() {}

    public NotaFiscal(String numero, Cliente cliente, List<Produto> produtos) {
        this.numero = numero;
        this.cliente = cliente;
        this.produtos = produtos;
    }

    public Long getId()              { return id; }
    public String getNumero()        { return numero; }
    public Cliente getCliente()      { return cliente; }
    public List<Produto> getProdutos(){ return produtos; }

    public Double calcularTotal() {
        return produtos.stream()
                .mapToDouble(Produto::getPreco)
                .sum();
    }

    @Override
    public String toString() {
        return "NotaFiscal{numero='" + numero +
                "', cliente=" + cliente.getNome() +
                ", total=" + calcularTotal() + "}";
    }
}