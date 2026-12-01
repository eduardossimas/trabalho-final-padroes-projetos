package paciente;

public class PacienteEstadoAlta extends PacienteEstado {

    private PacienteEstadoAlta() {};
    private static PacienteEstadoAlta instance = new PacienteEstadoAlta();
    public static PacienteEstadoAlta getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Alta";
    }
}
