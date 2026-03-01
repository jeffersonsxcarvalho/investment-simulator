package br.com.backendjava.resource;

import br.com.backendjava.entity.Produto;
import br.com.backendjava.repository.ProdutoRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

import java.util.List;

@Path("/produtos")
public class ProdutoResource {

    @Inject
    ProdutoRepository produtoRepository;

    @GET
    public List<Produto> listarProdutos() {
        return produtoRepository.listAll();
    }
}
