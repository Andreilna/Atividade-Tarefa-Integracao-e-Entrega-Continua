package br.com.andrei;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class NumberUtilsTest {

    private final NumberUtils utils = new NumberUtils();

    @Test
    @DisplayName("Verifica se número é par")
    void deveRetornarUmQuandoNumeroForPar() {
        int valor = 8;
        int esperado = 1;

        int resultado = utils.isEven(valor);

        System.out.println("[PAR] Valor: " + valor + " | Esperado: " + esperado + " | Resultado: " + resultado);

        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("Verifica se número é ímpar")
    void deveRetornarUmQuandoNumeroForImpar() {
        int valor = 7;
        int esperado = 1;

        int resultado = utils.isOdd(valor);

        System.out.println("[ÍMPAR] Valor: " + valor + " | Esperado: " + esperado + " | Resultado: " + resultado);

        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("Deve retornar o maior valor entre dois números")
    void deveRetornarMaiorNumero() {
        int a = 15;
        int b = 3;
        int esperado = 15;

        int resultado = utils.max(a, b);

        System.out.println("[MAX] Valores: " + a + ", " + b + " | Esperado: " + esperado + " | Resultado: " + resultado);

        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("Deve retornar o menor valor entre dois números")
    void deveRetornarMenorNumero() {
        int a = 2;
        int b = 9;
        int esperado = 2;

        int resultado = utils.min(a, b);

        System.out.println("[MIN] Valores: " + a + ", " + b + " | Esperado: " + esperado + " | Resultado: " + resultado);

        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("Cálculo de fatorial")
    void deveCalcularFatorialCorretamente() {
        int numero = 5;
        int esperado = 120;

        int resultado = utils.factorial(numero);

        System.out.println("[FATORIAL] Número: " + numero + " | Esperado: " + esperado + " | Resultado: " + resultado);

        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("Deve retornar valor absoluto corretamente")
    void deveCalcularValorAbsoluto() {
        int numero = -10;
        int esperado = 10;

        int resultado = utils.absolute(numero);

        System.out.println("[ABS] Número: " + numero + " | Esperado: " + esperado + " | Resultado: " + resultado);

        assertEquals(esperado, resultado);
    }
}
