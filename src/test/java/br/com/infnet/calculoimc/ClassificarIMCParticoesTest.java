package br.com.infnet.calculoimc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static br.com.infnet.CalculoIMC.classificarIMC;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ClassificarIMCParticoesTest {

    // -------------------------------------------------------------
    // PARTIÇÕES VÁLIDAS
    // Cada teste escolhe um valor típico dentro da faixa.
    // -------------------------------------------------------------

    @Test
    @DisplayName("IMC típico 10 → Magreza grave")
    void particaoMagrezaGrave() {
        assertEquals("Magreza grave", classificarIMC(10.0));
    }

    @Test
    @DisplayName("IMC típico 16.5 → Magreza moderada")
    void particaoMagrezaModerada() {
        assertEquals("Magreza moderada", classificarIMC(16.5));
    }

    @Test
    @DisplayName("IMC típico 18.0 → Magreza leve")
    void particaoMagrezaLeve() {
        assertEquals("Magreza leve", classificarIMC(18.0));
    }

    @Test
    @DisplayName("IMC típico 22 → Saudável")
    void particaoSaudavel() {
        assertEquals("Saudável", classificarIMC(22.0));
    }

    @Test
    @DisplayName("IMC típico 27 → Sobrepeso")
    void particaoSobrepeso() {
        assertEquals("Sobrepeso", classificarIMC(27.0));
    }

    @Test
    @DisplayName("IMC típico 32 → Obesidade Grau I")
    void particaoObesidadeGI() {
        assertEquals("Obesidade Grau I", classificarIMC(32.0));
    }

    @Test
    @DisplayName("IMC típico 37 → Obesidade Grau II")
    void particaoObesidadeGII() {
        assertEquals("Obesidade Grau II", classificarIMC(37.0));
    }

    @Test
    @DisplayName("IMC típico 50 → Obesidade Grau III")
    void particaoObesidadeGIII() {
        assertEquals("Obesidade Grau III", classificarIMC(50.0));
    }

    // -------------------------------------------------------------
    // PARTIÇÕES INVÁLIDAS
    // Valores fora de todos os intervalos (ex.: negativos)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC negativo deve lançar exceção")
    void particaoInvalidaNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> classificarIMC(-5.0));
        // Reportando uma falha grave no sistema. A falta de um valor mínima permite coisas como IMC 0 ou valores
        // negativos.
    }
}
