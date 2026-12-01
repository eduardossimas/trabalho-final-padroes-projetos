package paciente;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Observable;

public class Paciente extends Observable {

    private String cpf;
    private String nome;
    private Date dataNascimento;
    private String tipoSanguineo;
    private String planoSaude;
    private String alergias;
    private String telefone;
    private String email;
    private String enderecoLogradouro;
    private int enderecoNumero;
    private String enderecoCidade;
    private String enderecoUF;

    private PacienteEstado estado;
    private List<PacienteEstado> memento = new ArrayList<PacienteEstado>();

    public Paciente() {
        this.cpf = "";
        this.nome = "";
        this.estado = PacienteEstadoTriagem.getInstance();
        this.memento.add(this.estado);
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getTipoSanguineo() {
        return tipoSanguineo;
    }

    public void setTipoSanguineo(String tipoSanguineo) {
        this.tipoSanguineo = tipoSanguineo;
    }

    public String getPlanoSaude() {
        return planoSaude;
    }

    public void setPlanoSaude(String planoSaude) {
        this.planoSaude = planoSaude;
    }

    public String getAlergias() {
        return alergias;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEnderecoLogradouro() {
        return enderecoLogradouro;
    }

    public void setEnderecoLogradouro(String enderecoLogradouro) {
        this.enderecoLogradouro = enderecoLogradouro;
    }

    public int getEnderecoNumero() {
        return enderecoNumero;
    }

    public void setEnderecoNumero(int enderecoNumero) {
        this.enderecoNumero = enderecoNumero;
    }

    public String getEnderecoCidade() {
        return enderecoCidade;
    }

    public void setEnderecoCidade(String enderecoCidade) {
        this.enderecoCidade = enderecoCidade;
    }

    public String getEnderecoUF() {
        return enderecoUF;
    }

    public void setEnderecoUF(String enderecoUF) {
        this.enderecoUF = enderecoUF;
    }

    // State + Memento + Observer
    public PacienteEstado getEstado() {
        return this.estado;
    }

    public void setEstado(PacienteEstado estado) {
        this.estado = estado;
        this.memento.add(this.estado);
        setChanged();
        notifyObservers();
    }

    public String getNomeEstado() {
        return this.estado.getEstado();
    }

    public boolean internar() {
        return this.estado.internar(this);
    }

    public boolean estabilizar() {
        return this.estado.estabilizar(this);
    }

    public boolean agravar() {
        return this.estado.agravar(this);
    }

    public boolean darAlta() {
        return this.estado.darAlta(this);
    }

    public boolean declararObito() {
        return this.estado.declararObito(this);
    }

    public void restauraEstado(int indice) {
        if (indice < 0 || indice > this.memento.size() - 1) {
            throw new IllegalArgumentException("Índice inválido");
        }
        this.estado = this.memento.get(indice);
    }

    public List<PacienteEstado> getEstados() {
        return this.memento;
    }

    // Facade
    public boolean verificarLiberacaoAlta() {
        return PacienteFacade.verificarPendenciasAlta(this);
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "nome='" + nome + '\'' +
                ", estado='" + getNomeEstado() + '\'' +
                '}';
    }
}
