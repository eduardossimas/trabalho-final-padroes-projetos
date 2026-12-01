package prontuario;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AberturaProntuarioTest {

    @Test
    void deveEmitirDocumentosClinicos() {
        FabricaAtendimento fabrica = new FabricaClinica();
        AberturaProntuario abertura = new AberturaProntuario(fabrica);
        assertEquals("Protocolo de Atendimento Clínico", abertura.emitirProtocolo());
        assertEquals("Prontuário Clínico", abertura.emitirProntuario());
    }

    @Test
    void deveEmitirDocumentosCirurgicos() {
        FabricaAtendimento fabrica = new FabricaCirurgica();
        AberturaProntuario abertura = new AberturaProntuario(fabrica);
        assertEquals("Protocolo de Atendimento Cirúrgico", abertura.emitirProtocolo());
        assertEquals("Prontuário Cirúrgico", abertura.emitirProntuario());
    }
}
