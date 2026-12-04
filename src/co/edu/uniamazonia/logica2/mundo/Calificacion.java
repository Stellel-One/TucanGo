package co.edu.uniamazonia.logica2.mundo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa una evaluación emitida tras finalizar un viaje en TucanGo.
 *
 * <p>Invariante: el puntaje debe encontrarse en el rango cerrado {@code [1.0, 5.0]}
 * y el rol emisor no puede estar vacío.</p>
 */
public class Calificacion {
    private double puntaje;
    private String comentario;
    private String rolEmisor;
    private String fechaHora;

    /**
     * Crea una calificación con marca temporal actual.
     *
     * @param puntaje    valor entre 1.0 y 5.0.
     * @param comentario observación opcional del usuario.
     * @param rolEmisor  rol de quien emite la calificación (ej. {@code ESTUDIANTE} o {@code MOTORISTA}).
     * @throws IllegalArgumentException si el puntaje está fuera de rango o el rol emisor es vacío.
     */
    public Calificacion(double puntaje, String comentario, String rolEmisor) {
        this(puntaje, comentario, rolEmisor,
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
    }

    /**
     * Crea una calificación con fecha y hora explícitas.
     *
     * @param puntaje    valor entre 1.0 y 5.0.
     * @param comentario observación opcional del usuario.
     * @param rolEmisor  rol de quien emite la calificación.
     * @param fechaHora  marca temporal de registro.
     * @throws IllegalArgumentException si el puntaje está fuera de rango o los campos requeridos son vacíos.
     */
    public Calificacion(double puntaje, String comentario, String rolEmisor, String fechaHora) {
        setPuntaje(puntaje);
        setComentario(comentario);
        setRolEmisor(rolEmisor);
        setFechaHora(fechaHora);
    }

    /**
     * Valida si un puntaje cumple el invariante del dominio {@code [1.0, 5.0]}.
     *
     * @param puntaje valor numérico a evaluar.
     * @return {@code true} si es finito y está entre 1.0 y 5.0 inclusive.
     */
    public boolean validarPuntaje(double puntaje) {
        return !Double.isNaN(puntaje) && !Double.isInfinite(puntaje) && puntaje >= 1.0 && puntaje <= 5.0;
    }

    public double getPuntaje() {
        return puntaje;
    }

    /**
     * Actualiza el puntaje asegurando que permanezca en {@code [1.0, 5.0]}.
     *
     * @param puntaje nuevo puntaje.
     * @throws IllegalArgumentException si está fuera de rango.
     */
    public void setPuntaje(double puntaje) {
        if (!validarPuntaje(puntaje)) {
            throw new IllegalArgumentException("El puntaje debe estar entre 1.0 y 5.0.");
        }
        this.puntaje = puntaje;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = (comentario == null) ? "" : comentario.trim();
    }

    public String getRolEmisor() {
        return rolEmisor;
    }

    /**
     * Asigna el rol emisor validando que no sea nulo ni vacío.
     *
     * @param rolEmisor rol emisor.
     * @throws IllegalArgumentException si es nulo o vacío.
     */
    public void setRolEmisor(String rolEmisor) {
        if (rolEmisor == null || rolEmisor.trim().isEmpty()) {
            throw new IllegalArgumentException("El rol emisor no puede estar vacío.");
        }
        this.rolEmisor = rolEmisor.trim().toUpperCase();
    }

    public String getFechaHora() {
        return fechaHora;
    }

    /**
     * Asigna la marca temporal validando que no sea nula ni vacía.
     *
     * @param fechaHora fecha y hora del registro.
     * @throws IllegalArgumentException si es nula o vacía.
     */
    public void setFechaHora(String fechaHora) {
        if (fechaHora == null || fechaHora.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha y hora de la calificación no puede estar vacía.");
        }
        this.fechaHora = fechaHora.trim();
    }

    @Override
    public String toString() {
        return rolEmisor + " -> " + puntaje + "/5.0"
                + (comentario.isEmpty() ? "" : " (\"" + comentario + "\")")
                + " [" + fechaHora + "]";
    }
}
