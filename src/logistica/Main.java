package logistica;

import logistica.modelo.Cliente;
import logistica.modelo.Envio;
import logistica.modelo.GestorEnvios;
import logistica.modelo.Producto;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================================");
        System.out.println("   SISTEMA DE GESTIÓN - QUANTUM LOGÍSTICA S.A.  ");
        System.out.println("================================================");

        GestorEnvios gestor = new GestorEnvios();

        // ================================================
        // MÓDULO 1: Registro de clientes
        // ================================================
        System.out.println("\n--- MÓDULO 1: Registro de Clientes ---");

        Cliente cliente1 = new Cliente("CLI-001", "Transportes del Sur",
                                       "contacto@sur.cl", "+56912345678");
        Cliente cliente2 = new Cliente("CLI-002", "Logística Norte",
                                       "info@norte.cl", "+56998765432");

        cliente1.mostrarInformacion();
        System.out.println();
        cliente2.mostrarInformacion();

        // ================================================
        // MÓDULO 2: Registro de productos
        // ================================================
        System.out.println("\n--- MÓDULO 2: Registro de Productos ---");

        Producto producto1 = new Producto("PRD-001", "Cajas de archivo",
                                           2.5, 10);
        Producto producto2 = new Producto("PRD-002", "Equipos de cómputo",
                                           4.0, 5);
        Producto producto3 = new Producto("PRD-003", "Documentos legales",
                                           0.5, 20);
        Producto producto4 = new Producto("PRD-004", "Mobiliario de oficina",
                                           15.0, 3);

        producto1.mostrarInformacion();
        System.out.println();
        producto2.mostrarInformacion();
        System.out.println();
        producto3.mostrarInformacion();
        System.out.println();
        producto4.mostrarInformacion();

        // ================================================
        // MÓDULO 3: Registro de envíos con relaciones
        // ================================================
        System.out.println("\n--- MÓDULO 3: Registro de Envíos ---");

        // Envío 1: cliente1 con dos productos
        Envio envio1 = new Envio("ENV-001", "Santiago",
                                  "Valparaíso", 350.0, cliente1);
        envio1.agregarProducto(producto1);
        envio1.agregarProducto(producto2);
        System.out.println();
        envio1.mostrarInformacion();

        System.out.println();

        // Envío 2: cliente2 con dos productos
        Envio envio2 = new Envio("ENV-002", "Santiago",
                                  "Concepción", 420.0, cliente2);
        envio2.agregarProducto(producto3);
        envio2.agregarProducto(producto4);
        System.out.println();
        envio2.mostrarInformacion();

        // ================================================
        // MÓDULO 4: Gestión y control de errores
        // ================================================
        System.out.println("\n--- MÓDULO 4: Gestión y Control de Errores ---");

        // Registro exitoso
        System.out.println("\n> Registro envío 1:");
        gestor.registrarEnvio(envio1);

        System.out.println("\n> Registro envío 2:");
        gestor.registrarEnvio(envio2);

        // Intento de registro con envío sin productos
        System.out.println("\n> Envío sin productos:");
        Envio envioInvalido = new Envio("ENV-003", "Santiago",
                                         "Temuco", 380.0, cliente1);
        gestor.registrarEnvio(envioInvalido);

        // Intento de registro con envío nulo
        System.out.println("\n> Envío nulo:");
        gestor.registrarEnvio(null);

        // Cálculo de costos
        System.out.println("\n> Cálculo de costos:");
        gestor.calcularCosto(envio1);
        System.out.println();
        gestor.calcularCosto(envio2);

        // Peso con formato inválido
        System.out.println("\n> Peso con formato inválido:");
        gestor.procesarPesoIngresado("abc", envio1);

        // Peso con formato válido
        System.out.println("\n> Peso con formato válido:");
        gestor.procesarPesoIngresado("3.5", envio1);

        // ================================================
        // MÓDULO 5: Resumen general del sistema
        // ================================================
        System.out.println("\n--- MÓDULO 5: Resumen General ---");
        System.out.println("Clientes registrados  : 2");
        System.out.println("Productos registrados : 4");
        System.out.println("Envíos registrados    : 2");
        System.out.println("Total envío ENV-001   : $" +
                            envio1.calcularCostoTotal());
        System.out.println("Total envío ENV-002   : $" +
                            envio2.calcularCostoTotal());
        double totalGeneral = envio1.calcularCostoTotal() +
                              envio2.calcularCostoTotal();
        System.out.println("Total general         : $" + totalGeneral);

        System.out.println("\n================================================");
        System.out.println("        SISTEMA EJECUTADO CORRECTAMENTE         ");
        System.out.println("================================================");
    }
}