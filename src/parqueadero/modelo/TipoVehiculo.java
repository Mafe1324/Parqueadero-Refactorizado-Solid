package parqueadero.modelo;

public class TipoVehiculo {

    private String nombre;
    private String nombrePlural;
    private double tarifaHora;
    private int cupos;

    public TipoVehiculo(String nombre, String nombrePlural, double tarifaHora, int cupos) {
        this.nombre = nombre;
        this.nombrePlural = nombrePlural;
        this.tarifaHora = tarifaHora;
        this.cupos = cupos;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNombrePlural() {
        return nombrePlural;
    }

    public double getTarifaHora() {
        return tarifaHora;
    }

    public int getCupos() {
        return cupos;
    }
}