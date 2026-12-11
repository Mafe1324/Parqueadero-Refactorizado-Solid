package parqueadero.servicio;

import java.util.List;
import parqueadero.modelo.Registro;
import parqueadero.modelo.TipoVehiculo;
import parqueadero.util.FormatoMoneda;

public class ReporteMensual {

    private List<TipoVehiculo> tipos;

    public ReporteMensual(List<TipoVehiculo> tipos) {
        this.tipos = tipos;
    }

    public void generar(List<Registro> registros) {
        double ingresos = 0;
        for (Registro r : registros) {
            if (!r.activo) {
                ingresos = ingresos + r.valor;
            }
        }
        System.out.println("====== REPORTE MENSUAL =======");
        for (TipoVehiculo tipo : tipos) {
            int cantidad = 0;
            for (Registro r : registros) {
                if (r.tipoVehiculo == tipo) {
                    cantidad++;
                }
            }
            System.out.println(String.format("%-12s", tipo.getNombrePlural() + ":") + cantidad);
        }
        System.out.println("Ingresos:   " + FormatoMoneda.formatear(ingresos));
        System.out.println("==============================");
        System.out.println();
    }
}