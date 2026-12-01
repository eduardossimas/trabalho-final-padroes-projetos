package paciente;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PacienteFacadeTest {

    @Test
    void deveRetornarPendenciaFarmaciaAlta() {
        Paciente paciente = new PacienteBuilder().setCpf("10").setNome("José").build();
        SetorFarmacia.getInstancia().addPacientePendente(paciente);

        assertFalse(paciente.verificarLiberacaoAlta());
        SetorFarmacia.getInstancia().removerPacientePendente(paciente);
    }

    @Test
    void deveRetornarPendenciaExamesAlta() {
        Paciente paciente = new PacienteBuilder().setCpf("11").setNome("Clara").build();
        SetorExames.getInstancia().addPacientePendente(paciente);

        assertFalse(paciente.verificarLiberacaoAlta());
        SetorExames.getInstancia().removerPacientePendente(paciente);
    }

    @Test
    void deveRetornarPendenciaFinanceiroAlta() {
        Paciente paciente = new PacienteBuilder().setCpf("12").setNome("Bruno").build();
        SetorFinanceiro.getInstancia().addPacientePendente(paciente);

        assertFalse(paciente.verificarLiberacaoAlta());
        SetorFinanceiro.getInstancia().removerPacientePendente(paciente);
    }

    @Test
    void deveLiberarPacienteSemPendencias() {
        Paciente paciente = new PacienteBuilder().setCpf("13").setNome("Fernanda").build();
        assertTrue(paciente.verificarLiberacaoAlta());
    }
}
