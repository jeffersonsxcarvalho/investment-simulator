package br.com.backendjava;

import br.com.backendjava.dto.SimulacaoRequestDTO;
import br.com.backendjava.service.SimulacaoService;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertThrows;

@QuarkusTest
public class SimulacaoResourceTest {

    @Inject
    SimulacaoService simulacaoService = new SimulacaoService();

    @Test
    void deveRetornarErroSeJSONInvalido() {

        String body = """
                """;

        given()
                .header("Content-Type", "application/json")
                .body(body).when().post("/simulacoes")
                .then().statusCode(400);
    }

    @Test
    void deveLancarErroSeValorNull() {

        SimulacaoRequestDTO request = new SimulacaoRequestDTO();
        request.valor = null;
        request.prazoMeses = 12;

        assertThrows(IllegalArgumentException.class, () -> {
            simulacaoService.simular(request);
        });
    }

    @Test
    void deveLancarErroSeValorIgualZero() {

        SimulacaoRequestDTO request = new SimulacaoRequestDTO();
        request.valor = null;
        request.prazoMeses = 0;

        assertThrows(IllegalArgumentException.class, () -> {
            simulacaoService.simular(request);
        });
    }

    @Test
    void deveLancarErroSeValorMenorZero() {

        SimulacaoRequestDTO request = new SimulacaoRequestDTO();
        request.valor = null;
        request.prazoMeses = -12;

        assertThrows(IllegalArgumentException.class, () -> {
            simulacaoService.simular(request);
        });
    }

    @Test
    void deveLancarErroSePrazoNull() {

        SimulacaoRequestDTO request = new SimulacaoRequestDTO();
        request.valor = BigDecimal.valueOf(1000);
        request.prazoMeses = null;

        assertThrows(IllegalArgumentException.class, () -> {
            simulacaoService.simular(request);
        });
    }

    @Test
    void deveLancarErroSePrazoIgualZero() {

        SimulacaoRequestDTO request = new SimulacaoRequestDTO();
        request.valor = BigDecimal.valueOf(1000);
        request.prazoMeses = 0;

        assertThrows(IllegalArgumentException.class, () -> {
            simulacaoService.simular(request);
        });
    }

    @Test
    void deveLancarErroSePrazoMenorZero() {

        SimulacaoRequestDTO request = new SimulacaoRequestDTO();
        request.valor = BigDecimal.valueOf(1000);
        request.prazoMeses = -10;

        assertThrows(IllegalArgumentException.class, () -> {
            simulacaoService.simular(request);
        });
    }

    @Test
    void deveRetornarErroQuandoProdutoNaoExiste() {

        String body = """
                {
                  "clienteId": 1,
                  "valor": 10000,
                  "prazoMeses": 12,
                  "tipoProduto": "XYZ"
                }
                """;

        given()
                .header("Content-Type", "application/json")
                .body(body).when().post("/simulacoes")
                .then().statusCode(422);
    }

    @Test
    void deveCriarUmaSimulacao() {

        String body = """
                {
                  "clienteId": 1,
                  "valor": 11250,
                  "prazoMeses": 15,
                  "tipoProduto": "CDB"
                }
                """;

        given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post("/simulacoes").then().statusCode(200).body("resultadoSimulacao.valorFinal", notNullValue());
    }

}
