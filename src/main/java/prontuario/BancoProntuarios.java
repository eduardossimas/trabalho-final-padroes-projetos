package prontuario;

import java.util.HashMap;
import java.util.Map;

public class BancoProntuarios {

    private static Map<Integer, ProntuarioReal> prontuarios = new HashMap<>();

    public static ProntuarioReal getProntuario(Integer codigo) {
        return prontuarios.get(codigo);
    }

    public static void addProntuario(ProntuarioReal prontuario) {
        prontuarios.put(prontuario.getCodigo(), prontuario);
    }
}
