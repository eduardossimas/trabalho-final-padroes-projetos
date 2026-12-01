package paciente;

import java.util.Iterator;

public class CensoHospitalar {

    public static Integer contarPacientesInstaveis(CadastroPacientes cadastro) {
        int quantidade = 0;
        for (Paciente paciente : cadastro) {
            if (paciente.getEstado() == PacienteEstadoInstavel.getInstance()) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public static Integer contarTotalPacientes(CadastroPacientes cadastro) {
        int quantidade = 0;
        for (Iterator<Paciente> p = cadastro.iterator(); p.hasNext(); ) {
            quantidade++;
            p.next();
        }
        return quantidade;
    }
}
