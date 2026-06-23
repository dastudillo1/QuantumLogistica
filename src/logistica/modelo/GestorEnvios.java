package logistica.modelo;

public class GestorEnvios {

    // Registra un envío validando que el cliente no sea nulo
    public void registrarEnvio(Envio envio) {
        try {
            if (envio == null) {
                throw new IllegalArgumentException(
                    "El envío no puede ser nulo.");
            }
            if (envio.getCliente() == null) {
                throw new IllegalArgumentException(
                    "El envío debe tener un cliente asociado.");
            }
            if (envio.getProductos().isEmpty()) {
                throw new IllegalStateException(
                    "El envío debe contener al menos un producto.");
            }
            System.out.println("Envío registrado exitosamente: " +
                               envio.getIdEnvio() +
                               " | Cliente: " + envio.getCliente().getNombre());
        } catch (IllegalArgumentException e) {
            System.out.println("Error de argumento: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Error de estado: " + e.getMessage());
        } finally {
            System.out.println("Proceso de registro finalizado.");
        }
    }

    // Calcula el costo total validando que el peso sea válido
    public void calcularCosto(Envio envio) {
        try {
            if (envio == null) {
                throw new IllegalArgumentException(
                    "El envío no puede ser nulo.");
            }
            if (envio.calcularPesoTotal() <= 0) {
                throw new ArithmeticException(
                    "El peso total del envío debe ser mayor a 0.");
            }
            double costo = envio.calcularCostoTotal();
            System.out.println("Costo calculado para envío " +
                               envio.getIdEnvio() + ": $" + costo);
        } catch (IllegalArgumentException e) {
            System.out.println("Error de argumento: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Error de cálculo: " + e.getMessage());
        } finally {
            System.out.println("Proceso de cálculo finalizado.");
        }
    }

    // Convierte un peso ingresado como texto a número
    public void procesarPesoIngresado(String pesoTexto, Envio envio) {
        try {
            double peso = Double.parseDouble(pesoTexto);
            envio.getProductos().get(0).setPeso(peso);
            System.out.println("Peso actualizado correctamente: " +
                               peso + " kg");
        } catch (NumberFormatException e) {
            System.out.println("Error de formato: El valor '" + pesoTexto +
                               "' no es un número válido.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: El envío no tiene productos registrados.");
        } finally {
            System.out.println("Proceso de actualización finalizado.");
        }
    }
}