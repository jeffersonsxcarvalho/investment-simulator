package br.com.backendjava.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;


@Entity
@Table(name="produtos")
public class Produto {

    @Id
    @GeneratedValue
    public Long id;

    public String nome;

    public String tipoProduto;

    public BigDecimal rentabilidadeAnual;

    public String risco;

    public Integer prazoMinMeses;

    public Integer prazoMaxMeses;

    public BigDecimal valorMin;

    public BigDecimal valorMax;
}
