package parqueadero.servicio;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import parqueadero.pago.MedioPago;
import parqueadero.util.FormatoMoneda;

public class Caja {

    private Map<MedioPago, Double> totales = new LinkedHashMap<>();

    public Caja(List<MedioPago> medios) {
        for (MedioPago medio : medios) {
            totales.put(medio, 0.0);
        }
    }

    public void sumar(MedioPago medio, double valor) {
        totales.put(medio, totales.get(medio) + valor);
    }

    public void cerrar() {
        double total = 0;
        System.out.println("======= CIERRE DE CAJA =======");
        for (Map.Entry<MedioPago, Double> entrada : totales.entrySet()) {
            String nombre = entrada.getKey().getNombre();
            String etiqueta = nombre.charAt(0) + nombre.substring(1).toLowerCase() + ":";
            System.out.println(String.format("%-9s ", etiqueta) + FormatoMoneda.formatear(entrada.getValue()));
            total = total + entrada.getValue();
            entrada.setValue(0.0);
        }
        System.out.println("Total:    " + FormatoMoneda.formatear(total));
        System.out.println("==============================");
        System.out.println();
    }
}