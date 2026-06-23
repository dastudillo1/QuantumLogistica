package logistica.modelo;

import java.util.ArrayList;
import java.util.List;

public class Envio {

    // Atributos privados
    private String idEnvio;
    private String origen;
    private String destino;
    private double costoPorKg;

    // Relación de asociación con Cliente
    private Cliente cliente;

    // Relación de agregación con Producto
    private List<Producto> productos;

    // Constructor
    public Envio(String idEnvio, String origen, String destino,
                 double costoPorKg, Cliente cliente) {

        this.idEnvio = idEnvio;
        this.origen = origen;
        this.destino = destino;
        setCostoPorKg(costoPorKg);
        this.cliente = cliente;
        this.productos = new ArrayList<>();
    }

    // Getters
    public String getIdEnvio() {
        return idEnvio;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    public double getCostoPorKg() {
        return costoPorKg;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    // Setters con validación
    public void setIdEnvio(String idEnvio) {
        if (idEnvio == null || idEnvio.isEmpty()) {
            System.out.println("Error: El ID del envío no puede estar vacío.");
        } else {
            this.idEnvio = idEnvio;
        }
    }

    public void setOrigen(String origen) {
        if (origen == null || origen.isEmpty()) {
            System.out.println("Error: El origen no puede estar vacío.");
        } else {
            this.origen = origen;
        }
    }

    public void setDestino(String destino) {
        if (destino == null || destino.isEmpty()) {
            System.out.println("Error: El destino no puede estar vacío.");
        } else {
            this.destino = destino;
        }
    }

    public void setCostoPorKg(double costoPorKg) {
        if (costoPorKg < 0) {
            System.out.println(
                "Error: El costo no puede ser negativo. " +
                "Se asigna valor por defecto $0.0."
            );
            this.costoPorKg = 0.0;
        } else {
            this.costoPorKg = costoPorKg;
        }
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            System.out.println("Error: El cliente no puede ser nulo.");
        } else {
            this.cliente = cliente;
        }
    }

    // Agrega un producto al envío (agregación)
    public void agregarProducto(Producto producto) {
        if (producto == null) {
            System.out.println("Error: El producto no puede ser nulo.");
        } else {
            productos.add(producto);
            System.out.println("Producto agregado: " + producto.getDescripcion());
        }
    }

    // Calcula el peso total sumando todos los productos
    public double calcularPesoTotal() {
        double pesoTotal = 0;
        for (Producto p : productos) {
            pesoTotal += p.calcularPesoTotal();
        }
        return pesoTotal;
    }

    // Calcula el costo total del envío
    public double calcularCostoTotal() {
        return calcularPesoTotal() * costoPorKg;
    }

    // Muestra la información completa del envío
    public void mostrarInformacion() {
        System.out.println("=== Detalle del Envío ===");
        System.out.println("ID         : " + idEnvio);
        System.out.println("Cliente    : " + cliente.getNombre());
        System.out.println("Origen     : " + origen);
        System.out.println("Destino    : " + destino);
        System.out.println("Costo/kg   : $" + costoPorKg);

        System.out.println("--- Productos ---");
        for (Producto p : productos) {
            System.out.println(
                "  * " + p.getDescripcion() +
                " | Peso total: " + p.calcularPesoTotal() + " kg"
            );
        }

        System.out.println("Peso total : " + calcularPesoTotal() + " kg");
        System.out.println("Costo total: $" + calcularCostoTotal());
    }
}