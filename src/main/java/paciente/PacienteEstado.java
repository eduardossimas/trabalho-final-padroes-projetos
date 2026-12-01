package paciente;

public abstract class PacienteEstado {

    public abstract String getEstado();

    public boolean internar(Paciente paciente) {
        return false;
    }

    public boolean estabilizar(Paciente paciente) {
        return false;
    }

    public boolean agravar(Paciente paciente) {
        return false;
    }

    public boolean darAlta(Paciente paciente) {
        return false;
    }

    public boolean declararObito(Paciente paciente) {
        return false;
    }
}
