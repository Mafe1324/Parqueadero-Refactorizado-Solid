package parqueadero.pago;

public class Efectivo implements MedioPago {

    @Override
    public String getNombre() {
        return "EFECTIVO";
    }

    @Override
    public double aplicarRecargo(double valor) {
        return valor;
    }

    @Override
    public String generarReferencia() {
        return "";
    }
}