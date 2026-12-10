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

_(Se completa a medida que se haga cada refactorización.)_