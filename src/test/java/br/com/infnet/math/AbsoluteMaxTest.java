package br.com.infnet.math;

import br.com.infnet.AbsoluteMax;
import org.junit.jupiter.api.Test;

import static br.com.infnet.AbsoluteMax.getMaxValue;
import static org.junit.jupiter.api.Assertions.*;

class AbsoluteMaxTest {

    @Test
    void deveLancarExcecaoQuandoArrayForNull() {
        assertThrows(IllegalArgumentException.class,
                () -> getMaxValue((int[]) null));
    }

    @Test
    void deveLancarExcecaoQuandoArrayForVazio() {
        assertThrows(IllegalArgumentException.class,
                AbsoluteMax::getMaxValue);
    }

    @Test
    void deveRetornarUnicoElemento() {
        int result = getMaxValue(5);
        assertEquals(5, result);
    }

    @Test
    void deveRetornarMaiorValorAbsolutoPositivo() {
        int result = getMaxValue(1, 5, -3);
        assertEquals(5, result);
    }

    @Test
    void deveRetornarMaiorValorAbsolutoNegativo() {
        int result = getMaxValue(-10, 3, 4);
        assertEquals(-10, result);
    }

    @Test
    void deveRetornarPositivoQuandoModulosSaoIguais() {
        int result = getMaxValue(-8, 8);
        assertEquals(8, result);
    }

    @Test
    void deveRetornarPrimeiroQuandoAmbosSaoIguais() {
        int result = getMaxValue(7, 7);
        assertEquals(7, result);
    }

    @Test
    void deveFuncionarComDiversosValores() {
        int result = getMaxValue(1, -2, 3, -50, 49, 10);
        assertEquals(-50, result);
    }
}
