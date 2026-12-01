package paciente;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PacienteBuilderTest {

    @Test
    void deveRetornarExcecaoParaPacienteSemCpf() {
        try {
            PacienteBuilder builder = new PacienteBuilder();
            builder.setNome("João Silva")
                    .setEmail("joao@email.com")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("CPF inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaPacienteSemNome() {
        try {
            PacienteBuilder builder = new PacienteBuilder();
            builder.setCpf("123.456.789-00")
                    .setEmail("joao@email.com")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Nome inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarPacienteValido() {
        PacienteBuilder builder = new PacienteBuilder();
        Paciente paciente = builder
                .setCpf("123.456.789-00")
                .setNome("Maria Oliveira")
                .setTipoSanguineo("O+")
                .setPlanoSaude("Unimed")
                .setEmail("maria@email.com")
                .build();

        assertNotNull(paciente);
        assertEquals("Maria Oliveira", paciente.getNome());
        assertEquals("O+", paciente.getTipoSanguineo());
    }
}
