package br.com.infnet.viacep;

import br.com.infnet.ViaCepResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import java.io.IOException;
import java.net.http.HttpResponse;

import static br.com.infnet.viacep.ViaCepResponseHelper.GetResponse;
import static org.junit.jupiter.api.Assertions.*;

public class ViaCepParticoesTest {
    ObjectMapper mapper = new ObjectMapper();

    @Test
    void deveRetornarEnderecoCorretoParaCepValido() throws Exception {
        String cep = "01001000";

        HttpResponse<String> response = GetResponse(cep);

        assertEquals(200, response.statusCode());

        ViaCepResponse body = mapper.readValue(response.body(), ViaCepResponse.class);

        assertNull(body.erro());

        assertEquals("SP", body.uf());
        assertEquals("São Paulo", body.localidade());
    }

    @Test
    void deveRetornarErroParaCepNulo() throws Exception {
        String cep = null;

        HttpResponse<String> response = GetResponse(cep);

        assertEquals(400, response.statusCode());
    }

    @Test
    void deveRetornarErroParaCepComLetras() throws Exception {
        String cep = "S59EO2I6";

        HttpResponse<String> response = GetResponse(cep);

        assertEquals(400, response.statusCode());
    }

    @Test
    void deveRetornarErroParaCepInvalido() throws IOException, InterruptedException {
        String cep = "99999999";

        HttpResponse<String> response = GetResponse(cep);

        assertEquals(200, response.statusCode());

        ViaCepResponse body = mapper.readValue(response.body(), ViaCepResponse.class);

        assertTrue(body.erro());
    }

    @Test
    void deveRetornarListaDeEnderecos() throws IOException, InterruptedException {
        String uf = "SP";
        String cidade = "São Paulo";
        String logradouro = "Avenida Paulista";

        HttpResponse<String> response = GetResponse(uf, cidade, logradouro);

        assertEquals(200, response.statusCode());

        ViaCepResponse[] body = mapper.readValue(response.body(), ViaCepResponse[].class);

        assertTrue(body.length > 0);

        assertEquals("SP", body[0].uf());
        assertEquals("São Paulo", body[0].localidade());
    }

    @Test
    void deveRetornarListaVazia() throws IOException, InterruptedException {
        String uf = "SP";
        String cidade = "São Paulo";
        String logradouro = "Rua dos Bobos";

        HttpResponse<String> response = GetResponse(uf, cidade, logradouro);

        assertEquals(200, response.statusCode());

        ViaCepResponse[] body = mapper.readValue(response.body(), ViaCepResponse[].class);

        assertEquals(0, body.length );
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/viacep_decision_table.csv", numLinesToSkip = 1)
    void testViaCepDecisionTable(String uf,
                                 String cidade,
                                 String logradouro,
                                 int expectedStatus,
                                 String expectedContains) throws Exception {

        HttpResponse<String> response = GetResponse(uf, cidade, logradouro);

        assertEquals(expectedStatus, response.statusCode());

        String body = response.body();
        assertTrue(body.contains(expectedContains),
                "Esperava que o corpo contivesse: " + expectedContains + " mas foi: " + body);
    }
}
