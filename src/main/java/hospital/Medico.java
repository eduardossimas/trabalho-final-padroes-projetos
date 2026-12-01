package hospital;

import paciente.Paciente;

import java.util.Observable;
import java.util.Observer;

public class Medico implements Observer {

    private String nome;
    private String crm;
    private String ultimaNotificacao;

    public Medico(String nome, String crm) {
        this.nome = nome;
        this.crm = crm;
    }

    public String getNome() {
        return nome;
    }

    public String getCrm() {
        return crm;
    }

    public String getUltimaNotificacao() {
        return this.ultimaNotificacao;
    }

    public void acompanharPaciente(Paciente paciente) {
        paciente.addObserver(this);
    }

    @Override
    public void update(Observable paciente, Object arg1) {
        this.ultimaNotificacao = this.nome + ", atualização no " + paciente.toString();
    }
}
