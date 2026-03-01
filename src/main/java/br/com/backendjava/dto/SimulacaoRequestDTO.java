package br.com.backendjava.dto;

import java.math.BigDecimal;

public class SimulacaoRequestDTO {

    public Long clienteId;

    public BigDecimal valor;

    public Integer prazoMeses;

    public String tipoProduto;

    public SimulacaoRequestDTO(){}
}
