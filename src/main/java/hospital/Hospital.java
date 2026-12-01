package hospital;

public class Hospital {

    private ElementoHospitalar estrutura;

    public void setEstrutura(ElementoHospitalar estrutura) {
        this.estrutura = estrutura;
    }

    public String getEstrutura() {
        if (this.estrutura == null) {
            throw new NullPointerException("Hospital sem estrutura");
        }
        return this.estrutura.getEstrutura();
    }
}
