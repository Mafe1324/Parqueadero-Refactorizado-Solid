package parqueadero.pago;

public interface MedioPago {

    String getNombre();

    double aplicarRecargo(double valor);

    String generarReferencia();
}