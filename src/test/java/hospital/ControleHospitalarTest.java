package hospital;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ControleHospitalarTest {

    @Test
    void deveRetornarNomeHospital() {
        ControleHospitalar.getInstance().setNomeHospital("Hospital Universitário UFJF");
        assertEquals("Hospital Universitário UFJF", ControleHospitalar.getInstance().getNomeHospital());
    }

    @Test
    void deveRetornarUsuarioLogado() {
        ControleHospitalar.getInstance().setUsuarioLogado("Dr. Carlos");
        assertEquals("Dr. Carlos", ControleHospitalar.getInstance().getUsuarioLogado());
    }

    @Test
    void deveControlarLeitos() {
        ControleHospitalar controle = ControleHospitalar.getInstance();
        controle.setLeitosTotais(10);
        controle.setLeitosOcupados(0);

        assertTrue(controle.ocuparLeito());
        assertEquals(9, controle.getLeitosDisponiveis());
        assertTrue(controle.liberarLeito());
        assertEquals(10, controle.getLeitosDisponiveis());
        assertFalse(controle.liberarLeito());
    }
}
