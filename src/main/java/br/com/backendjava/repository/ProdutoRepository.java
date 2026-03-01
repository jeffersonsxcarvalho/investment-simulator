package br.com.backendjava.repository;

import br.com.backendjava.entity.Produto;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;

@ApplicationScoped
public class ProdutoRepository implements PanacheRepository<Produto> {
    public Produto buscarProdutoElegivel (String tipoProduto, BigDecimal valor, Integer prazoMeses) {
        return find(
                "tipoProduto = ?1 and prazoMinMeses <= ?2 and prazoMaxMeses >= ?2 and valorMin <= ?3 and valorMax >= ?3",
                tipoProduto, prazoMeses, valor
        ).firstResult();
    }
}
