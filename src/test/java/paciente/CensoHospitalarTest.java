package paciente;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CensoHospitalarTest {

    @Test
    void deveContarPacientesInstaveisETotal() {
        Paciente p1 = new PacienteBuilder().setCpf("1").setNome("Marco").build();
        p1.internar();
        p1.agravar();

        Paciente p2 = new PacienteBuilder().setCpf("2").setNome("Lucas").build();
        p2.internar();

        Paciente p3 = new PacienteBuilder().setCpf("3").setNome("Carla").build();
        p3.internar();
        p3.agravar();

        CadastroPacientes cadastro = new CadastroPacientes(p1, p2, p3);

        assertEquals(2, CensoHospitalar.contarPacientesInstaveis(cadastro));
        assertEquals(3, CensoHospitalar.contarTotalPacientes(cadastro));
    }
}
