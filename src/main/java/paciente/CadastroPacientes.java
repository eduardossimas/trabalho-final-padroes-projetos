package paciente;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class CadastroPacientes implements Iterable<Paciente> {

    private List<Paciente> pacientes = new ArrayList<Paciente>();

    public CadastroPacientes(Paciente... pacientes) {
        this.pacientes = new ArrayList<Paciente>(Arrays.asList(pacientes));
    }

    public void adicionar(Paciente paciente) {
        this.pacientes.add(paciente);
    }

    @Override
    public Iterator<Paciente> iterator() {
        return pacientes.iterator();
    }
}
