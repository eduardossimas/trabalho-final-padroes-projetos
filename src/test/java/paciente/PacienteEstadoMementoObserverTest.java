package paciente;

import hospital.Medico;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PacienteEstadoMementoObserverTest {

    private Paciente paciente;

    @BeforeEach
    void setUp() {
        paciente = new PacienteBuilder()
                .setCpf("111.222.333-44")
                .setNome("Ana Paula")
                .build();
    }

    @Test
    void deveInternarPacienteEmTriagem() {
        assertEquals("Triagem", paciente.getNomeEstado());
        assertTrue(paciente.internar());
        assertEquals(PacienteEstadoEstavel.getInstance(), paciente.getEstado());
    }

    @Test
    void naoDeveAgravarPacienteEmTriagem() {
        assertFalse(paciente.agravar());
    }

    @Test
    void deveAgravarEEstabilizarPaciente() {
        assertTrue(paciente.internar());
        assertTrue(paciente.agravar());
        assertEquals("Instável", paciente.getNomeEstado());
        assertTrue(paciente.estabilizar());
        assertEquals("Estável", paciente.getNomeEstado());
    }

    @Test
    void naoDeveDarAltaParaPacienteInstavel() {
        paciente.internar();
        paciente.agravar();
        assertFalse(paciente.darAlta());
    }

    @Test
    void naoDeveTransitarAposAltaOuObito() {
        paciente.darAlta();
        assertFalse(paciente.internar());
        assertFalse(paciente.agravar());
    }

    @Test
    void deveArmazenarERestaurarEstadosMemento() {
        paciente.internar();
        paciente.agravar();
        assertEquals(3, paciente.getEstados().size());

        paciente.restauraEstado(1);
        assertEquals(PacienteEstadoEstavel.getInstance(), paciente.getEstado());
    }

    @Test
    void deveRetornarExcecaoIndiceInvalidoMemento() {
        try {
            paciente.restauraEstado(5);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Índice inválido", e.getMessage());
        }
    }

    @Test
    void deveNotificarMedicoAoMudarEstadoPaciente() {
        Medico medico = new Medico("Dr. Pedro", "CRM-12345");
        medico.acompanharPaciente(paciente);

        paciente.internar();
        assertEquals("Dr. Pedro, atualização no Paciente{nome='Ana Paula', estado='Estável'}",
                medico.getUltimaNotificacao());

        paciente.agravar();
        assertEquals("Dr. Pedro, atualização no Paciente{nome='Ana Paula', estado='Instável'}",
                medico.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarMedicoNaoInscrito() {
        Medico medico = new Medico("Dra. Júlia", "CRM-99999");
        paciente.internar();
        assertNull(medico.getUltimaNotificacao());
    }
}
