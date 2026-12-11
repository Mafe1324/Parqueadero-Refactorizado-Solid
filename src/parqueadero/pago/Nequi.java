package parqueadero.pago;

public class Nequi implements MedioPago {

    private int consecutivo = 1000;

    @Override
    public String getNombre() {
        return "NEQUI";
    }

    @Override
    public double aplicarRecargo(double valor) {
        return valor;
    }

    @Override
    public String generarReferencia() {
        consecutivo++;
        return "NEQUI-" + consecutivo;
    }
}