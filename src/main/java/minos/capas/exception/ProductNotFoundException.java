package minos.capas.exception;

/**
 * Excepción personalizada para cuando un producto no existe.
 * Se lanza desde la Capa de Servicio.
 */
public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id) {
        super("Producto con ID " + id + " no fue encontrado.");
    }
}
