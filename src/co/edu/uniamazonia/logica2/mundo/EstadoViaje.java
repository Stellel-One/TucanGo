package co.edu.uniamazonia.logica2.mundo;

/**
 * Representa los estados del ciclo de vida de un viaje en TucanGo.
 *
 * <p>Flujo válido: {@code SOLICITADO -> ACEPTADO -> EN_CURSO -> FINALIZADO},
 * o transición a {@code CANCELADO} mientras no esté {@code FINALIZADO}.</p>
 */
public enum EstadoViaje {
    SOLICITADO,
    ACEPTADO,
    EN_CURSO,
    FINALIZADO,
    CANCELADO
}
