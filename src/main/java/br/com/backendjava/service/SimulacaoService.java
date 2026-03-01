package br.com.backendjava.service;

import br.com.backendjava.dto.ProdutoDTO;
import br.com.backendjava.dto.ResultadoSimulacaoDTO;
import br.com.backendjava.dto.SimulacaoRequestDTO;
import br.com.backendjava.dto.SimulacaoResponseDTO;
import br.com.backendjava.entity.Produto;
import br.com.backendjava.entity.Simulacao;
import br.com.backendjava.repository.ProdutoRepository;
import br.com.backendjava.repository.SimulacaoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@ApplicationScoped
public class SimulacaoService {

    @Inject
    ProdutoRepository produtoRepository;

    @Inject
    SimulacaoRepository simulacaoRepository;

    @Transactional
    public SimulacaoResponseDTO simular(SimulacaoRequestDTO request) {

        //VALIDAR

        if (request == null) {
            throw new WebApplicationException("Corpo da requisição (JSON) não enviado ou inválido", 400);
        }

        if(request.valor == null || request.valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }

        if(request.prazoMeses == null || request.prazoMeses <= 0) {
            throw new IllegalArgumentException("Prazo deve ser positivo");
        }

        // BUSCAR PRODUTO

        Produto produto = produtoRepository
                .buscarProdutoElegivel(request.tipoProduto, request.valor, request.prazoMeses);

        if(produto == null) {
            throw new WebApplicationException("Não há produto elegível", 422);
        }

        // ENTIDADE SIMULAÇÃO

        Simulacao simulacao = new Simulacao();



        simulacao.clienteId = request.clienteId;
        simulacao.produtoNome = produto.nome;
        simulacao.tipoProduto = produto.tipoProduto;
        simulacao.valorInvestido = request.valor;
        simulacao.prazoMeses = request.prazoMeses;
        simulacao.rentabilidadeAplicada = produto.rentabilidadeAnual;
        simulacao.valorFinal = simulacao.calcularValorFinal(request.valor, request.prazoMeses, produto.rentabilidadeAnual);
        simulacao.dataSimulacao = LocalDateTime.now();

        // PERSISTIR SIMULAÇÃO NO BANCO DE DADOS

        simulacaoRepository.persist(simulacao);

        // CRIAR DTO DE PRODUTO PARA TRANSFERÊNCIA DE DADOS NA API

        ProdutoDTO produtoDTO = new ProdutoDTO();
        produtoDTO.id = produto.id;
        produtoDTO.nome = produto.nome;
        produtoDTO.tipo = produto.tipoProduto;
        produtoDTO.rentabilidade = produto.rentabilidadeAnual;
        produtoDTO.risco = produto.risco;

        // RESULTADO DA SIMULAÇÃO

        ResultadoSimulacaoDTO resultado = new ResultadoSimulacaoDTO();
        resultado.valorFinal = simulacao.valorFinal;
        resultado.prazoMeses = request.prazoMeses;

        // CRIAR RESPOSTA

        SimulacaoResponseDTO response = new SimulacaoResponseDTO();
        response.produtoValidado = produtoDTO;
        response.resultadoSimulacao = resultado;
        response.dataSimulacao = LocalDateTime.now();

        return response;

    }
}
