package br.com.infnet.calculoimc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static br.com.infnet.CalculoIMC.classificarIMC;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculoIMCLimitesTest {

    // -------------------------------------------------------------
    // 1. MAGREZA GRAVE — (0 até <16.0)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 0 deve retornar 'Magreza grave'")
    void magrezaGraveMin() {
        assertEquals("Magreza grave", classificarIMC(0));
    }

    @Test
    @DisplayName("IMC = 15.999 deve retornar 'Magreza grave'")
    void magrezaGraveMaxMenosUm() {
        assertEquals("Magreza grave", classificarIMC(15.999));
    }

    @Test
    @DisplayName("IMC = 16.0 deve retornar 'Magreza moderada'")
    void magrezaGraveMax() {
        assertEquals("Magreza moderada", classificarIMC(16.0));
    }

    // -------------------------------------------------------------
    // 2. MAGREZA MODERADA — [16.0 até <17.0)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 16.0 deve retornar 'Magreza moderada'")
    void magrezaModeradaMin() {
        assertEquals("Magreza moderada", classificarIMC(16.0));
    }

    @Test
    @DisplayName("IMC = 16.999 deve retornar 'Magreza moderada'")
    void magrezaModeradaMaxMenosUm() {
        assertEquals("Magreza moderada", classificarIMC(16.999));
    }

    @Test
    @DisplayName("IMC = 17.0 deve retornar 'Magreza leve'")
    void magrezaModeradaMax() {
        assertEquals("Magreza leve", classificarIMC(17.0));
    }

    // -------------------------------------------------------------
    // 3. MAGREZA LEVE — [17.0 até <18.5)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 17.0 deve retornar 'Magreza leve'")
    void magrezaLeveMin() {
        assertEquals("Magreza leve", classificarIMC(17.0));
    }

    @Test
    @DisplayName("IMC = 18.499 deve retornar 'Magreza leve'")
    void magrezaLeveMaxMenosUm() {
        assertEquals("Magreza leve", classificarIMC(18.499));
    }

    @Test
    @DisplayName("IMC = 18.5 deve retornar 'Saudável'")
    void magrezaLeveMax() {
        assertEquals("Saudável", classificarIMC(18.5));
    }

    // -------------------------------------------------------------
    // 4. SAUDÁVEL — [18.5 até <25.0)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 18.5 deve retornar 'Saudável'")
    void saudavelMin() {
        assertEquals("Saudável", classificarIMC(18.5));
    }

    @Test
    @DisplayName("IMC = 24.999 deve retornar 'Saudável'")
    void saudavelMaxMenosUm() {
        assertEquals("Saudável", classificarIMC(24.999));
    }

    @Test
    @DisplayName("IMC = 25.0 deve retornar 'Sobrepeso'")
    void saudavelMax() {
        assertEquals("Sobrepeso", classificarIMC(25.0));
    }

    // -------------------------------------------------------------
    // 5. SOBREPESO — [25.0 até <30.0)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 25.0 deve retornar 'Sobrepeso'")
    void sobrepesoMin() {
        assertEquals("Sobrepeso", classificarIMC(25.0));
    }

    @Test
    @DisplayName("IMC = 29.999 deve retornar 'Sobrepeso'")
    void sobrepesoMaxMenosUm() {
        assertEquals("Sobrepeso", classificarIMC(29.999));
    }

    @Test
    @DisplayName("IMC = 30.0 deve retornar 'Obesidade Grau I'")
    void sobrepesoMax() {
        assertEquals("Obesidade Grau I", classificarIMC(30.0));
    }

    // -------------------------------------------------------------
    // 6. OBESIDADE GRAU I — [30.0 até <35.0)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 30.0 deve retornar 'Obesidade Grau I'")
    void obesidadeGImin() {
        assertEquals("Obesidade Grau I", classificarIMC(30.0));
    }

    @Test
    @DisplayName("IMC = 34.999 deve retornar 'Obesidade Grau I'")
    void obesidadeGImaxMenosUm() {
        assertEquals("Obesidade Grau I", classificarIMC(34.999));
    }

    @Test
    @DisplayName("IMC = 35.0 deve retornar 'Obesidade Grau II'")
    void obesidadeGImax() {
        assertEquals("Obesidade Grau II", classificarIMC(35.0));
    }

    // -------------------------------------------------------------
    // 7. OBESIDADE GRAU II — [35.0 até <40.0)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 35.0 deve retornar 'Obesidade Grau II'")
    void obesidadeGIImin() {
        assertEquals("Obesidade Grau II", classificarIMC(35.0));
    }

    @Test
    @DisplayName("IMC = 39.999 deve retornar 'Obesidade Grau II'")
    void obesidadeGIImaxMenosUm() {
        assertEquals("Obesidade Grau II", classificarIMC(39.999));
    }

    @Test
    @DisplayName("IMC = 40.0 deve retornar 'Obesidade Grau III'")
    void obesidadeGIImax() {
        assertEquals("Obesidade Grau III", classificarIMC(40.0));
    }

    // -------------------------------------------------------------
    // 8. OBESIDADE GRAU III — [40.0 até infinito)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 40.0 deve retornar 'Obesidade Grau III'")
    void obesidadeGIIImin() {
        assertEquals("Obesidade Grau III", classificarIMC(40.0));
    }

    @Test
    @DisplayName("IMC muito alto deve retornar 'Obesidade Grau III'")
    void obesidadeGIIIalta() {
        assertEquals("Obesidade Grau III", classificarIMC(500.0));
    }

    @Test
    @DisplayName("IMC negativo deveria lançar exceção")
    void imcNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> classificarIMC(-1));
        // Reportando uma falha grave no sistema. A falta de um valor mínima permite coisas como IMC 0 ou valores
        // negativos.
    }
}
