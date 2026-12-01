package prontuario;

public class ProntuarioCirurgico implements DocumentoProntuario {

    @Override
    public String emitir() {
        return "Prontuário Cirúrgico";
    }
}
