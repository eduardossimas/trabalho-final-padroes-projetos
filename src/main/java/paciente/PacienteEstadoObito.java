package paciente;

public class PacienteEstadoObito extends PacienteEstado {

    private PacienteEstadoObito() {};
    private static PacienteEstadoObito instance = new PacienteEstadoObito();
    public static PacienteEstadoObito getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Óbito";
    }
}
