package monitoramento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MonitoramentoTest {

    @Test
    void deveCalcularCustoMonitoramentoBasico() {
        Dispositivo dispositivo = new Telemetria();
        MonitoramentoBasico monitoramento = new MonitoramentoBasico(100.0f);
        monitoramento.setDispositivo(dispositivo);
        assertEquals(100.0f, monitoramento.calcularCusto(), 0.01f);
    }

    @Test
    void deveCalcularCustoMonitoramentoCardiacoComTelemetria() {
        Dispositivo dispositivo = new Telemetria();
        MonitoramentoCardiaco monitoramento = new MonitoramentoCardiaco(200.0f);
        monitoramento.setDispositivo(dispositivo);
        assertEquals(240.0f, monitoramento.calcularCusto(), 0.01f);
    }

    @Test
    void deveCalcularCustoMonitoramentoSinaisVitaisComMonitorBeiraLeito() {
        Dispositivo dispositivo = new MonitorBeiraLeito();
        MonitoramentoSinaisVitais monitoramento = new MonitoramentoSinaisVitais(50.0f);
        monitoramento.setDispositivo(dispositivo);
        monitoramento.setNumHoras(4);
        assertEquals(220.0f, monitoramento.calcularCusto(), 0.01f);
    }
}
