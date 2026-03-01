package br.com.backendjava;

import br.com.backendjava.entity.Simulacao;
import br.com.backendjava.service.SimulacaoService;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

@QuarkusTest
public class SimulacaoServiceTest {

    @Inject
    SimulacaoService simulacaoService;

    @Test
    void deveCalcularValorFinal() {

        Simulacao simulacao = new Simulacao();


        BigDecimal valor = BigDecimal.valueOf(1000);
        Integer prazo = 12;
        BigDecimal taxa = BigDecimal.valueOf(0.01);

        BigDecimal resultado = simulacao.calcularValorFinal(valor, prazo, taxa);
    }

}

