package prontuario;

import hospital.ProfissionalSaude;

import java.util.Arrays;
import java.util.List;

public class ProntuarioReal implements IProntuario {

    private Integer codigo;
    private String nomePaciente;
    private String tipoSanguineo;
    private String diagnostico;
    private String prescricao;

    public ProntuarioReal(int codigo) {
        this.codigo = codigo;
        ProntuarioReal objeto = BancoProntuarios.getProntuario(codigo);
        this.nomePaciente = objeto.nomePaciente;
        this.tipoSanguineo = objeto.tipoSanguineo;
        this.diagnostico = objeto.diagnostico;
        this.prescricao = objeto.prescricao;
    }

    public ProntuarioReal(Integer codigo, String nomePaciente, String tipoSanguineo, String diagnostico, String prescricao) {
        this.codigo = codigo;
        this.nomePaciente = nomePaciente;
        this.tipoSanguineo = tipoSanguineo;
        this.diagnostico = diagnostico;
        this.prescricao = prescricao;
    }

    public Integer getCodigo() {
        return codigo;
    }

    @Override
    public List<String> obterDadosBasicos() {
        return Arrays.asList(this.nomePaciente, this.tipoSanguineo);
    }

    @Override
    public List<String> obterDadosSigilosos(ProfissionalSaude profissional) {
        return Arrays.asList(this.diagnostico, this.prescricao);
    }
}
