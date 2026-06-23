package logistica.modelo;

public class Cliente {

    // Atributos privados
    private String idCliente;
    private String nombre;
    private String email;
    private String telefono;

    // Constructor parametrizado
    public Cliente(String idCliente, String nombre,
                   String email, String telefono) {

        this.idCliente = idCliente;
        setNombre(nombre);
        setEmail(email);
        setTelefono(telefono);
    }

    // Constructor por defecto
    public Cliente() {
        this.idCliente = "SIN-ID";
        this.nombre = "Sin nombre";
        this.email = "Sin email";
        this.telefono = "Sin teléfono";
    }

    // Getters
    public String getIdCliente() {
        return idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    // Setters con validación
    public void setIdCliente(String idCliente) {
        if (idCliente == null || idCliente.isEmpty()) {
            System.out.println("Error: El ID del cliente no puede estar vacío.");
        } else {
            this.idCliente = idCliente;
        }
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            System.out.println("Error: El nombre no puede estar vacío.");
            this.nombre = "Sin nombre";
        } else {
            this.nombre = nombre;
        }
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            System.out.println("Error: El email ingresado no es válido.");
            this.email = "Sin email";
        } else {
            this.email = email;
        }
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.isEmpty()) {
            System.out.println("Error: El teléfono no puede estar vacío.");
            this.telefono = "Sin teléfono";
        } else {
            this.telefono = telefono;
        }
    }

    // Muestra la información del cliente
    public void mostrarInformacion() {
        System.out.println("=== Detalle del Cliente ===");
        System.out.println("ID       : " + idCliente);
        System.out.println("Nombre   : " + nombre);
        System.out.println("Email    : " + email);
        System.out.println("Teléfono : " + telefono);
    }
}