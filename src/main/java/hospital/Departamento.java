package hospital;

import java.util.ArrayList;
import java.util.List;

public class Departamento extends ElementoHospitalar {

    private List<ElementoHospitalar> elementos;

    public Departamento(String descricao) {
        super(descricao);
        this.elementos = new ArrayList<ElementoHospitalar>();
    }

    public void addElemento(ElementoHospitalar elemento) {
        this.elementos.add(elemento);
    }

    @Override
    public String getEstrutura() {
        String saida = "";
        saida = "Departamento: " + this.getDescricao() + "\n";
        for (ElementoHospitalar elemento : elementos) {
            saida += elemento.getEstrutura();
        }
        return saida;
    }
}
