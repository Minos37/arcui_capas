package minos.capas.exception;

/**
 * Excepción personalizada para errores de reglas de negocio.
 * Se lanza desde la Capa de Servicio cuando se viola alguna validación de negocio.
 */
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
