package parqueadero.impresion;

import java.time.LocalDateTime;

import parqueadero.modelo.Registro;

public class ImpresoraTiquetes {

     public void imprimirEntrada(Registro registro) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE ENTRADA");
        System.out.println("==============================");
        System.out.println("Vehiculo: " + registro.tipo + " " + registro.identificador);
        System.out.println("Cliente:  " + registro.cliente.getNombre());
        System.out.println("Entrada:  " + registro.horaEntrada.toLocalTime());
        System.out.println("==============================");
        System.out.println();
    }

    public void imprimirSalida(Registro registro, LocalDateTime hora, long horas, String textoValor, String referencia) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE SALIDA");
        System.out.println("==============================");
        System.out.println("Vehiculo: " + registro.tipo + " " + registro.identificador);
        System.out.println("Cliente:  " + registro.cliente.getNombre());
        System.out.println("Entrada:  " + registro.horaEntrada.toLocalTime());
        System.out.println("Salida:   " + hora.toLocalTime());
        System.out.println("Tiempo:   " + horas + " h");
        System.out.println("Valor:    " + textoValor);
        System.out.println("Pago:     " + registro.medioPago);
        if (!referencia.equals("")) {
            System.out.println("Ref.:     " + referencia);
        }
        System.out.println("==============================");
    }
    
}
