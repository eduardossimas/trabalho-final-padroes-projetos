package prontuario;

import hospital.ProfissionalSaude;

import java.util.List;

public class ProntuarioProxy implements IProntuario {

    private ProntuarioReal prontuario;
    private Integer codigo;

    public ProntuarioProxy(Integer codigo) {
        this.codigo = codigo;
    }

    @Override
    public List<String> obterDadosBasicos() {
        if (this.prontuario == null) {
            this.prontuario = new ProntuarioReal(this.codigo);
        }
        return this.prontuario.obterDadosBasicos();
    }

    @Override
    public List<String> obterDadosSigilosos(ProfissionalSaude profissional) {
        if (!profissional.isMedicoAutorizado()) {
            throw new IllegalArgumentException("Profissional não autorizado");
        }
        if (this.prontuario == null) {
            this.prontuario = new ProntuarioReal(this.codigo);
        }
        return this.prontuario.obterDadosSigilosos(profissional);
    }
}
