package faturamento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContaPacienteTest {

    @Test
    void deveCobrarSUS() {
        ContaPaciente conta = new ContaPaciente();
        conta.cobrarSUS(500.0f, 100.0f);
        assertEquals(0.0f, conta.getValorFinal(), 0.01f);
    }

    @Test
    void deveCobrarConvenio() {
        ContaPaciente conta = new ContaPaciente();
        conta.cobrarConvenio(500.0f, 100.0f);
        assertEquals(180.0f, conta.getValorFinal(), 0.01f);
    }

    @Test
    void deveCobrarParticular() {
        ContaPaciente conta = new ContaPaciente();
        conta.cobrarParticular(500.0f, 100.0f);
        assertEquals(600.0f, conta.getValorFinal(), 0.01f);
    }

    @Test
    void deveCalcularParcela() {
        ContaPaciente conta = new ContaPaciente();
        conta.calcularParcela(600.0f, 3.0f);
        assertEquals(200.0f, conta.getValorFinal(), 0.01f);
    }

    @Test
    void naoDeveDividirPorZeroNoParcelamento() {
        try {
            ContaPaciente conta = new ContaPaciente();
            conta.calcularParcela(600.0f, 0.0f);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Divisão por zero", e.getMessage());
        }
    }
}
