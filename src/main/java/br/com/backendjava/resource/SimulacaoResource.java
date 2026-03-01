package br.com.backendjava.resource;


import br.com.backendjava.dto.SimulacaoRequestDTO;
import br.com.backendjava.dto.SimulacaoResponseDTO;
import br.com.backendjava.entity.Simulacao;
import br.com.backendjava.repository.SimulacaoRepository;
import br.com.backendjava.service.SimulacaoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.awt.*;
import java.util.List;

@Path("/simulacoes")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SimulacaoResource {

    @Inject
    SimulacaoService simulacaoService;

    @Inject
    SimulacaoRepository simulacaoRepository;

    @POST
    public SimulacaoResponseDTO criarSimulacao(SimulacaoRequestDTO request) {

        return simulacaoService.simular(request);

    }

    @GET
    public List<Simulacao> buscarPorCliente(@QueryParam("clienteId") Long clienteId) {

        return simulacaoRepository.list("clienteId", clienteId);
    }

}






















