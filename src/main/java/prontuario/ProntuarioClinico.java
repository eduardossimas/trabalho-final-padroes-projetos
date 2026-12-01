package prontuario;

public class ProntuarioClinico implements DocumentoProntuario {

    @Override
    public String emitir() {
        return "Prontuário Clínico";
    }
}
