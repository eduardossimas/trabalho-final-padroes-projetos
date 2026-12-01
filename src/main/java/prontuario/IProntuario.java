package prontuario;

import hospital.ProfissionalSaude;

import java.util.List;

public interface IProntuario {
    List<String> obterDadosBasicos();
    List<String> obterDadosSigilosos(ProfissionalSaude profissional);
}
