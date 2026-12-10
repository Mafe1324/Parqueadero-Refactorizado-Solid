package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;

public class CalculadoraTarifa {

    public long calcularHoras(LocalDateTime entrada, LocalDateTime salida) {
        long minutos = Duration.between(entrada, salida).toMinutes();
        long horas = minutos / 60;
        if (minutos % 60 != 0) {
            horas = horas + 1;
        }
        return horas;
    }

    public double calcularValorBase(String tipo, long horas) {
        if (tipo.equals("CARRO")) {
            return horas * 4000;
        } else if (tipo.equals("MOTO")) {
            return horas * 2000;
        } else if (tipo.equals("BICICLETA")) {
            return horas * 500;
        }
        return 0;
    }
}