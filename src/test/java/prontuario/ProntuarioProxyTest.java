package prontuario;

import hospital.ProfissionalSaude;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ProntuarioProxyTest {

    @BeforeEach
    void setUp() {
        BancoProntuarios.addProntuario(new ProntuarioReal(1, "João", "A+", "Pneumonia", "Amoxicilina 500mg"));
        BancoProntuarios.addProntuario(new ProntuarioReal(2, "Maria", "O-", "Fratura", "Analgésico"));
    }

    @Test
    void deveRetornarDadosBasicosProntuario() {
        ProntuarioProxy prontuario = new ProntuarioProxy(1);
        assertEquals(Arrays.asList("João", "A+"), prontuario.obterDadosBasicos());
    }

    @Test
    void deveRetornarDadosSigilososParaMedicoAutorizado() {
        ProfissionalSaude medico = new ProfissionalSaude("Dr. Lucas", true);
        ProntuarioProxy prontuario = new ProntuarioProxy(2);
        assertEquals(Arrays.asList("Fratura", "Analgésico"), prontuario.obterDadosSigilosos(medico));
    }

    @Test
    void deveRetornarExcecaoProfissionalNaoAutorizado() {
        try {
            ProfissionalSaude recepcionista = new ProfissionalSaude("Marcos", false);
            ProntuarioProxy prontuario = new ProntuarioProxy(2);
            prontuario.obterDadosSigilosos(recepcionista);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Profissional não autorizado", e.getMessage());
        }
    }
}
