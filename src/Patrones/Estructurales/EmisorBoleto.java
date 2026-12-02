package Patrones.Estructurales;

import Model.Boletos;

/** Abstracción Bridge: la emisión se separa del canal usado para mostrarla. */
public class EmisorBoleto {
    private final CanalEmision canal;

    public EmisorBoleto(CanalEmision canal) {
        if (canal == null) throw new IllegalArgumentException("Debe indicar un canal de emisión.");
        this.canal = canal;
    }

    public void emitir(Boletos boleto) {
        if (boleto == null) throw new IllegalArgumentException("El boleto es obligatorio.");
        canal.enviar("BOLETO DE VIAJE EPPO\n" + boleto.getResumen());
    }
}
