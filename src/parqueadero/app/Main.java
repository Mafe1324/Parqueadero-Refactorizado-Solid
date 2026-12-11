package parqueadero.app;

import java.time.LocalDateTime;
import java.util.List;
import parqueadero.impresion.ImpresoraTiquetes;
import parqueadero.modelo.Bicicleta;
import parqueadero.modelo.Camioneta;
import parqueadero.modelo.Carro;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Moto;
import parqueadero.modelo.TipoVehiculo;
import parqueadero.notificacion.NotificadorCorreo;
import parqueadero.pago.Daviplata;
import parqueadero.pago.Efectivo;
import parqueadero.pago.MedioPago;
import parqueadero.pago.Nequi;
import parqueadero.pago.Tarjeta;
import parqueadero.repositorio.RepositorioMemoria;
import parqueadero.roles.Administrador;
import parqueadero.roles.Taquillero;
import parqueadero.servicio.Caja;
import parqueadero.servicio.CalculadoraTarifa;
import parqueadero.servicio.ParqueaderoService;
import parqueadero.servicio.ReporteMensual;

public class Main {

    public static void main(String[] args) {
        TipoVehiculo carro = new TipoVehiculo("CARRO", "Carros", 4000, 2);
        TipoVehiculo moto = new TipoVehiculo("MOTO", "Motos", 2000, 3);
        TipoVehiculo bicicleta = new TipoVehiculo("BICICLETA", "Bicicletas", 500, 5);
        TipoVehiculo camioneta = new TipoVehiculo("CAMIONETA", "Camionetas", 5000, 1);
        List<TipoVehiculo> tipos = List.of(carro, moto, bicicleta, camioneta);

        List<MedioPago> medios = List.of(new Efectivo(), new Tarjeta(), new Nequi(), new Daviplata());

        ParqueaderoService servicio = new ParqueaderoService(
                new RepositorioMemoria(),
                new NotificadorCorreo(),
                new ImpresoraTiquetes(),
                new CalculadoraTarifa(),
                new Caja(medios),
                new ReporteMensual(tipos),
                medios);

        Taquillero taquillero = new Taquillero("Pedro", servicio);
        Administrador administrador = new Administrador("Laura", servicio);

        Cliente ana = new Cliente("Ana Gomez", "ana@correo.com", false);
        Cliente luis = new Cliente("Luis Rios", null, true);
        Cliente marta = new ClienteMensualidad("Marta Lopez", "marta@correo.com");
        Cliente jorge = new Cliente("Jorge Perez", null, false);

        taquillero.registrarEntrada(new Carro("ABC123", carro), ana, LocalDateTime.of(2026, 11, 27, 8, 0));
        taquillero.registrarEntrada(new Moto("XYZ98F", moto), luis, LocalDateTime.of(2026, 11, 27, 8, 15));
        taquillero.registrarEntrada(new Bicicleta("B-07", bicicleta), luis, LocalDateTime.of(2026, 11, 27, 8, 30));
        taquillero.registrarEntrada(new Carro("DEF456", carro), marta, LocalDateTime.of(2026, 11, 27, 9, 0));
        taquillero.registrarEntrada(new Carro("GHI789", carro), jorge, LocalDateTime.of(2026, 11, 27, 9, 10));

        taquillero.registrarSalida("ABC123", LocalDateTime.of(2026, 11, 27, 10, 20), "EFECTIVO");
        taquillero.registrarSalida("XYZ98F", LocalDateTime.of(2026, 11, 27, 9, 0), "NEQUI");
        taquillero.registrarSalida("B-07", LocalDateTime.of(2026, 11, 27, 12, 0), "TARJETA");
        taquillero.registrarSalida("DEF456", LocalDateTime.of(2026, 11, 27, 17, 0), "EFECTIVO");
        taquillero.registrarSalida("ZZZ000", LocalDateTime.of(2026, 11, 27, 17, 5), "EFECTIVO");
        
        taquillero.registrarEntrada(new Camioneta("JKL321", camioneta), jorge, LocalDateTime.of(2026, 11, 27, 13, 0));
        taquillero.registrarSalida("JKL321", LocalDateTime.of(2026, 11, 27, 15, 30), "DAVIPLATA");

        administrador.cerrarCaja();
        administrador.generarReporteMensual();
        administrador.enviarCorreoPromocional("Este fin de semana la primera hora es gratis.");
    }
}