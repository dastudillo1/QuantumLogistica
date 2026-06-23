package logistica.modelo;

public class Producto {

    // Atributos privados
    private String idProducto;
    private String descripcion;
    private double peso;
    private int cantidad;

    // Constructor parametrizado
    public Producto(String idProducto, String descripcion,
                    double peso, int cantidad) {

        this.idProducto = idProducto;
        setDescripcion(descripcion);
        setPeso(peso);
        setCantidad(cantidad);
    }

    // Constructor por defecto
    public Producto() {
        this.idProducto = "SIN-ID";
        this.descripcion = "Sin descripción";
        this.peso = 0.1;
        this.cantidad = 1;
    }

    // Getters
    public String getIdProducto() {
        return idProducto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPeso() {
        return peso;
    }

    public int getCantidad() {
        return cantidad;
    }

    // Setters con validación
    public void setIdProducto(String idProducto) {
        if (idProducto == null || idProducto.isEmpty()) {
            System.out.println("Error: El ID del producto no puede estar vacío.");
        } else {
            this.idProducto = idProducto;
        }
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.isEmpty()) {
            System.out.println("Error: La descripción no puede estar vacía.");
            this.descripcion = "Sin descripción";
        } else {
            this.descripcion = descripcion;
        }
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            System.out.println(
                "Error: El peso debe ser mayor a 0. " +
                "Se asigna valor por defecto 0.1 kg."
            );
            this.peso = 0.1;
        } else {
            this.peso = peso;
        }
    }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            System.out.println(
                "Error: La cantidad debe ser mayor a 0. " +
                "Se asigna valor por defecto 1."
            );
            this.cantidad = 1;
        } else {
            this.cantidad = cantidad;
        }
    }

    // Calcula el peso total del producto
    public double calcularPesoTotal() {
        return peso * cantidad;
    }

    // Muestra la información del producto
    public void mostrarInformacion() {
        System.out.println("=== Detalle del Producto ===");
        System.out.println("ID          : " + idProducto);
        System.out.println("Descripción : " + descripcion);
        System.out.println("Peso unit.  : " + peso + " kg");
        System.out.println("Cantidad    : " + cantidad);
        System.out.println("Peso total  : " + calcularPesoTotal() + " kg");
    }
}