package parqueadero.servicio;

import parqueadero.util.FormatoMoneda;

public class Caja {

    private double totalEfectivo = 0;
    private double totalTarjeta = 0;
    private double totalNequi = 0;

    public void sumarEfectivo(double valor) {
        totalEfectivo = totalEfectivo + valor;
    }

    public void sumarTarjeta(double valor) {
        totalTarjeta = totalTarjeta + valor;
    }

    public void sumarNequi(double valor) {
        totalNequi = totalNequi + valor;
    }

    public void cerrar() {
        double total = totalEfectivo + totalTarjeta + totalNequi;
        System.out.println("======= CIERRE DE CAJA =======");
        System.out.println("Efectivo: " + FormatoMoneda.formatear(totalEfectivo));
        System.out.println("Tarjeta:  " + FormatoMoneda.formatear(totalTarjeta));
        System.out.println("Nequi:    " + FormatoMoneda.formatear(totalNequi));
        System.out.println("Total:    " + FormatoMoneda.formatear(total));
        System.out.println("==============================");
        System.out.println();
        totalEfectivo = 0;
        totalTarjeta = 0;
        totalNequi = 0;
    }
}