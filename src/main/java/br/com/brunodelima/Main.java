package br.com.brunodelima;

import br.com.brunodelima.dao.*;
import br.com.brunodelima.infra.JPAUtil;
import br.com.brunodelima.model.*;
import jakarta.persistence.EntityManager;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        EntityManager em = JPAUtil.getEntityManager();

        // --- CADASTROS num único contexto ---
        em.getTransaction().begin();

        Cliente cliente = new Cliente("Bruce Lima", "123.456.789-00", "bruce@email.com", "(19) 99999-8888");
        Produto p1      = new Produto("Teclado Mecânico", 350.00, "Redragon");
        Produto p2      = new Produto("Mouse Gamer", 180.00, "Logitech");

        em.persist(cliente);
        em.persist(p1);
        em.persist(p2);

        em.persist(new Estoque(p1, 0));
        em.persist(new Estoque(p2, 0));

        NotaFiscal nota = new NotaFiscal("NF-001", cliente, List.of(p1, p2));
        em.persist(nota);

        em.getTransaction().commit();
        em.close();

        // --- LISTAGENS ---
        IClienteDao    clienteDao = new ClienteDaoImpl();
        IProdutoDao    produtoDao = new ProdutoDaoImpl();
        INotaFiscalDao notaDao    = new NotaFiscalDaoImpl();

        System.out.println("\n--- CLIENTES ---");
        clienteDao.listarTodos().forEach(System.out::println);

        System.out.println("\n--- PRODUTOS ---");
        produtoDao.listarTodos().forEach(System.out::println);

        System.out.println("\n--- NOTAS FISCAIS ---");
        notaDao.listarTodos().forEach(System.out::println);

        JPAUtil.close();
    }
}