package br.com.infnet.viacep;

import br.com.infnet.ViaCepResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import java.io.IOException;
import java.net.http.HttpResponse;

import static br.com.infnet.viacep.ViaCepResponseHelper.GetResponse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ViaCepLimitesTest {
    ObjectMapper mapper = new ObjectMapper();

    @Test
    void deveRetornarErroCepVazio() throws IOException, InterruptedException {
        String cep = "";

        HttpResponse<String> response = GetResponse(cep);

        assertEquals(400, response.statusCode());
    }

    @Test
    void deveRetornarErroCep7Digitos() throws IOException, InterruptedException {
        String cep = "2593721";

        HttpResponse<String> response = GetResponse(cep);

        assertEquals(400, response.statusCode());
    }

    @Test
    void deveRetornarEnderecoValido() throws IOException, InterruptedException {
        String cep = "25937216";

        HttpResponse<String> response = GetResponse(cep);

        assertEquals(200, response.statusCode());

        ViaCepResponse body = mapper.readValue(response.body(), ViaCepResponse.class);

        assertEquals("RJ", body.uf());
        assertEquals("Magé", body.localidade());
    }

    @Test
    void deveRetornarErroCep9Digitos() throws IOException, InterruptedException {
        String cep = "259372160";

        HttpResponse<String> response = GetResponse(cep);

        assertEquals(400, response.statusCode());
    }

    @ParameterizedTest
    @CsvFileSource(
            resources = "/viacep_value_limits.csv",
            numLinesToSkip = 1
    )
    void testViaCepValueLimits(
            String uf,
            String cidade,
            String logradouro,
            int expectedStatus,
            String expectedContains
    ) throws Exception {

        uf = normalize(uf);
        cidade = normalize(cidade);
        logradouro = normalize(logradouro);

        HttpResponse<String> response = GetResponse(uf, cidade, logradouro);

        assertEquals(expectedStatus, response.statusCode());

        assertTrue(
                response.body().contains(expectedContains),
                "Corpo não continha o esperado: " + expectedContains + "\n mas sim: " + response.body()
        );
    }

    private static String normalize(String value) {
        if (value == null) return null;

        if (value.equals("BIG")) {
            return "A".repeat(1500);
        }

        return value;
    }
}
