package parqueadero.modelo;

public class Vehiculo {

    protected String identificador;
    protected TipoVehiculo tipoVehiculo;

    public Vehiculo(String identificador, TipoVehiculo tipoVehiculo) {
        this.identificador = identificador;
        this.tipoVehiculo = tipoVehiculo;
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getTipo() {
        return tipoVehiculo.getNombre();
    }

    public TipoVehiculo getTipoVehiculo() {
        return tipoVehiculo;
    }
}