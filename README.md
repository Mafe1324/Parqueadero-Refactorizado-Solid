# Refactorización SOLID - Parqueadero El Parque

## Parte 1. Análisis de violaciones SOLID

| Principio | Clase y método | Problema identificado | Cambio futuro que se vuelve difícil |
|---|---|---|---|
| SRP (Responsabilidad única) | `ParqueaderoService.registrarSalida` | Un solo método calcula el tiempo, la tarifa y el descuento, procesa el medio de pago, acumula la caja, imprime el tiquete y envía el correo. La clase además cierra caja, genera el reporte y envía promociones. | Cambiar el formato del tiquete o el texto del correo obliga a modificar el método que calcula el cobro, con riesgo de dañarlo. |
| OCP (Abierto/cerrado) | `ParqueaderoService.registrarEntrada` (switch de cupos), `registrarSalida` (if de tarifas y switch de medios de pago), `cerrarCaja` y `generarReporteMensual` | Las reglas de cada tipo de vehículo y de cada medio de pago están escritas como condicionales repartidos en varios métodos. | Agregar camionetas o Daviplata obliga a modificar cuatro o cinco métodos que ya funcionan. |
| LSP (Sustitución de Liskov) | `Bicicleta.getPlaca()` y `ClienteMensualidad.pagar()` | Las subclases lanzan `UnsupportedOperationException` en métodos que la clase padre promete. Por eso `ParqueaderoService` usa `instanceof Bicicleta` e `instanceof ClienteMensualidad` para evitarlas. | Cada nuevo vehículo sin placa o cada nuevo tipo de cliente obliga a agregar otro `instanceof` en el servicio. |
| ISP (Segregación de interfaces) | Interfaz `OperacionesParqueadero`, implementada por `Taquillero` y `Administrador` | La interfaz obliga a cada rol a implementar operaciones que no le corresponden: `Administrador` lanza excepción en entradas y salidas, y `Taquillero` lanza excepción en `cerrarCaja` y deja vacíos el reporte y la promoción. | Agregar una operación nueva del administrador obliga a modificar también el `Taquillero`. |
| DIP (Inversión de dependencias) | `ParqueaderoService` (atributos `repositorio` y `notificador`), `Taquillero` y `Administrador` (constructor) | El servicio crea con `new` las clases concretas `RepositorioMemoria` y `NotificadorCorreo`, y los roles dependen de la clase concreta `ParqueaderoService`. | Guardar en una base de datos o notificar por SMS o WhatsApp obliga a modificar el servicio en lugar de solo cambiar la pieza que se conecta. |

## Parte 2. Cambios realizados

### SRP (Responsabilidad única)
`ParqueaderoService` hacía todo. Se separaron sus responsabilidades en clases propias:
- `FormatoMoneda`: da formato a los valores en pesos (antes estaba repetido en varios métodos).
- `ImpresoraTiquetes`: imprime los tiquetes de entrada y salida.
- `CalculadoraTarifa`: calcula las horas cobradas y el valor base.
- `Caja`: acumula los totales por medio de pago y hace el cierre.
- `ReporteMensual`: genera el reporte mensual.

Ahora el servicio solo coordina el flujo de entrada y salida.

### LSP (Sustitución de Liskov)
- `Vehiculo` ahora tiene `getIdentificador()`, que funciona para todos los vehículos. La bicicleta devuelve su código de ficha y ya no lanza `UnsupportedOperationException`.
- `Cliente` ahora tiene `calcularValor()` y `describirValor()`. `ClienteMensualidad` los sobrescribe para cobrar 0 y mostrar "Mensualidad", en lugar de lanzar una excepción en `pagar()`.
- Con esto se eliminaron todos los `instanceof` del servicio.

### OCP (Abierto/cerrado)
- Se creó `TipoVehiculo`, que guarda el nombre, el nombre en plural, la tarifa por hora y los cupos. Ya no hay `switch` ni `if` por tipo de vehículo para cupos, tarifas o el reporte.
- Se creó la interfaz `MedioPago` con las implementaciones `Efectivo`, `Tarjeta` y `Nequi`. Cada una define su recargo y su referencia. La `Caja` acumula los totales por medio de pago sin conocer cuáles existen.
- Agregar un vehículo o un medio de pago nuevo ya no obliga a modificar código existente.

### ISP (Segregación de interfaces)
La interfaz `OperacionesParqueadero` se dividió en `OperacionesTaquilla` (entradas y salidas) y `OperacionesAdministracion` (cierre de caja, reporte y promociones). `Taquillero` y `Administrador` implementan solo lo que les corresponde, sin métodos vacíos ni excepciones.

### DIP (Inversión de dependencias)
- Se crearon las interfaces `RepositorioRegistros` y `Notificador`, implementadas por `RepositorioMemoria` y `NotificadorCorreo`.
- `ParqueaderoService` recibe todas sus dependencias por el constructor en lugar de crearlas con `new`.
- `Taquillero` y `Administrador` dependen de las interfaces, no de la clase concreta del servicio.
- `Main` es el único lugar donde se crean los objetos y se arma la aplicación.

## Parte 3. Extensión

Gracias a la refactorización, los dos cambios se hicieron **sin modificar clases que ya funcionaban** y sin agregar condicionales:
- **Camioneta:** se creó la clase `Camioneta` y en `Main` se registró su tipo con tarifa de $5.000 por hora y 1 cupo.
- **Daviplata:** se creó la clase `Daviplata`, que implementa `MedioPago`, sin recargo y con referencias desde `DAVIPLATA-2001`, y se agregó a la lista de medios en `Main`.

Resultado: el tiquete de la camioneta muestra $15.000 y la referencia DAVIPLATA-2001, el cierre de caja muestra Daviplata: $15.000 y un total de $30.654, y el reporte muestra Camionetas: 1 con ingresos de $30.654.