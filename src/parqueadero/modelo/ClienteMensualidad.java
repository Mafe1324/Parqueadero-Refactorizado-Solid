package parqueadero.modelo;

public class ClienteMensualidad extends Cliente {

    public ClienteMensualidad(String nombre, String correo) {
        super(nombre, correo, false);
    }

    @Override
    public double calcularValor(double valorBase) {
        return 0;
    }

    @Override
    public String describirValor(double valor) {
        return "Mensualidad";
    }
}