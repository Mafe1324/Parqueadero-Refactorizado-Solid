package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;
import parqueadero.modelo.TipoVehiculo;

public class CalculadoraTarifa {

    public long calcularHoras(LocalDateTime entrada, LocalDateTime salida) {
        long minutos = Duration.between(entrada, salida).toMinutes();
        long horas = minutos / 60;
        if (minutos % 60 != 0) {
            horas = horas + 1;
        }
        return horas;
    }

    public double calcularValorBase(TipoVehiculo tipo, long horas) {
    return horas * tipo.getTarifaHora();
    
    }
}