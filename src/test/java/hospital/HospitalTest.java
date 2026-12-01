package hospital;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HospitalTest {

    @Test
    void deveRetornarEstruturaHospital() {
        Departamento deptClinica = new Departamento("Clínica Médica");
        Setor setorEnfermaria = new Setor("Enfermaria Geral", 20);
        deptClinica.addElemento(setorEnfermaria);

        Departamento deptCirurgia = new Departamento("Centro Cirúrgico");
        Setor setorUTI = new Setor("UTI Pós-Operatória", 10);
        deptCirurgia.addElemento(setorUTI);

        Departamento estrutura = new Departamento("Hospital Central");
        estrutura.addElemento(deptClinica);
        estrutura.addElemento(deptCirurgia);

        Hospital hospital = new Hospital();
        hospital.setEstrutura(estrutura);

        assertEquals(
                "Departamento: Hospital Central\n" +
                "Departamento: Clínica Médica\n" +
                "Setor: Enfermaria Geral - leitos: 20\n" +
                "Departamento: Centro Cirúrgico\n" +
                "Setor: UTI Pós-Operatória - leitos: 10\n",
                hospital.getEstrutura()
        );
    }

    @Test
    void deveRetornarExcecaoHospitalSemEstrutura() {
        try {
            Hospital hospital = new Hospital();
            hospital.getEstrutura();
            fail();
        } catch (NullPointerException e) {
            assertEquals("Hospital sem estrutura", e.getMessage());
        }
    }
}
