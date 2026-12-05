/**
 * Registro (record) inmutable que representa una cosecha de una finca ecuatoriana.
 * Java genera automáticamente: constructor, getters (finca(), cultivo()...),
 * equals(), hashCode() y toString().
 */
public record Cosecha(String finca, String cultivo, String provincia,
                      double kg, double precioKg) {

    // Método de instancia: ingreso bruto de la cosecha en dólares
    public double ingreso() {
        return kg * precioKg;
    }
}
