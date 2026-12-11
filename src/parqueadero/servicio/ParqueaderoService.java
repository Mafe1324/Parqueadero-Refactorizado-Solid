package parqueadero.servicio;

import java.time.LocalDateTime;
import java.util.List;
import parqueadero.impresion.ImpresoraTiquetes;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.Registro;
import parqueadero.modelo.Vehiculo;
import parqueadero.notificacion.Notificador;
import parqueadero.pago.MedioPago;
import parqueadero.repositorio.RepositorioRegistros;
import parqueadero.roles.OperacionesAdministracion;
import parqueadero.roles.OperacionesTaquilla;

public class ParqueaderoService implements OperacionesTaquilla, OperacionesAdministracion {

    private RepositorioRegistros repositorio;
    private Notificador notificador;
    private ImpresoraTiquetes impresora;
    private CalculadoraTarifa calculadora;
    private Caja caja;
    private ReporteMensual reporte;
    private List<MedioPago> medios;

    public ParqueaderoService(RepositorioRegistros repositorio, Notificador notificador,
            ImpresoraTiquetes impresora, CalculadoraTarifa calculadora,
            Caja caja, ReporteMensual reporte, List<MedioPago> medios) {
        this.repositorio = repositorio;
        this.notificador = notificador;
        this.impresora = impresora;
        this.calculadora = calculadora;
        this.caja = caja;
        this.reporte = reporte;
        this.medios = medios;
    }

    @Override
    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador = vehiculo.getIdentificador();
        int cupos = vehiculo.getTipoVehiculo().getCupos();

        if (repositorio.contarActivosPorTipo(vehiculo.getTipo()) >= cupos) {
            System.out.println("No hay cupo para " + vehiculo.getTipo() + " (" + identificador + ")");
            System.out.println();
            return;
        }

        Registro registro = new Registro();
        registro.identificador = identificador;
        registro.tipo = vehiculo.getTipo();
        registro.tipoVehiculo = vehiculo.getTipoVehiculo();
        registro.cliente = cliente;
        registro.horaEntrada = hora;
        registro.activo = true;
        repositorio.guardar(registro);

        impresora.imprimirEntrada(registro);
    }

    @Override
    public void registrarSalida(String identificador, LocalDateTime hora, String medioPago) {
        Registro registro = repositorio.buscarActivo(identificador);
        if (registro == null) {
            System.out.println("No se encontro el vehiculo " + identificador);
            System.out.println();
            return;
        }

        MedioPago medio = buscarMedio(medioPago);
        if (medio == null) {
            System.out.println("Medio de pago no valido: " + medioPago);
            System.out.println();
            return;
        }

        long horas = calculadora.calcularHoras(registro.horaEntrada, hora);
        double valor = calculadora.calcularValorBase(registro.tipoVehiculo, horas);
        valor = registro.cliente.calcularValor(valor);
        valor = medio.aplicarRecargo(valor);
        String referencia = medio.generarReferencia();
        caja.sumar(medio, valor);

        registro.cliente.pagar(valor);

        registro.horaSalida = hora;
        registro.valor = valor;
        registro.medioPago = medio.getNombre();
        registro.activo = false;

        String textoValor = registro.cliente.describirValor(valor);
        impresora.imprimirSalida(registro, hora, horas, textoValor, referencia);

        if (registro.cliente.getCorreo() != null) {
            notificador.enviar(registro.cliente.getCorreo(), "Salida registrada",
                    "Su vehiculo " + registro.identificador + " salio a las " + hora.toLocalTime() + ".");
        }
        System.out.println();
    }

    private MedioPago buscarMedio(String nombre) {
        for (MedioPago medio : medios) {
            if (medio.getNombre().equals(nombre)) {
                return medio;
            }
        }
        return null;
    }

    @Override
    public void cerrarCaja() {
        caja.cerrar();
    }

    @Override
    public void generarReporteMensual() {
        reporte.generar(repositorio.listar());
    }

    @Override
    public void enviarCorreoPromocional(String mensaje) {
        for (Registro r : repositorio.listar()) {
            if (r.cliente.getCorreo() != null) {
                notificador.enviar(r.cliente.getCorreo(), "Promocion", mensaje);
            }
        }
        System.out.println();
    }
}