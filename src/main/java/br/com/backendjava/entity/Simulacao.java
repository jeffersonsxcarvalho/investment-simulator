package br.com.backendjava.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Entity
@Table(name="simulacoes")
public class Simulacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public Long clienteId;

    public String produtoNome;

    public String tipoProduto;

    public BigDecimal valorInvestido;

    public Integer prazoMeses;

    public BigDecimal rentabilidadeAplicada;

    public BigDecimal valorFinal;

    public LocalDateTime dataSimulacao;


    public BigDecimal calcularValorFinal(BigDecimal valor, Integer prazo, BigDecimal taxa) {

        BigDecimal taxaMensal = taxa.divide(BigDecimal.valueOf(12), 8, RoundingMode.HALF_UP);

        BigDecimal taxaMaisUm = taxaMensal.add(BigDecimal.ONE);

        BigDecimal valorFinalBruto = valor.multiply(taxaMaisUm.pow(prazo, MathContext.DECIMAL128));

        return valorFinalBruto.setScale(2, RoundingMode.HALF_UP);
    }
}
