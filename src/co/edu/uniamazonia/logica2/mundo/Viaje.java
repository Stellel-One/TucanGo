package co.edu.uniamazonia.logica2.mundo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * Representa un trayecto universitario dentro del ecosistema TucanGo.
 *
 * <p>Implementa {@link IGenerableTicket} para emitir el ticket digital consolidado del viaje,
 * encapsula su máquina de estados y gestiona hasta 2 calificaciones (una por rol emisor)
 * en un {@link ArrayList} instanciado en el constructor.</p>
 */
public class Viaje implements IGenerableTicket {
    private String codigoViaje;
    private String origen;
    private String destino;
    private double tarifa;
    private EstadoViaje estado;
    private String fechaHora;
    private Pago pago;
    private ArrayList<Calificacion> calificaciones;

    /**
     * Crea un viaje en estado {@link EstadoViaje#SOLICITADO} e inicializa su colección de calificaciones.
     *
     * <p><b>Precondiciones:</b> {@code codigoViaje}, {@code origen} y {@code destino} no vacíos;
     * {@code tarifa >= 0} y finita.</p>
     * <p><b>Postcondición:</b> el viaje queda listo en estado {@code SOLICITADO} con lista vacía no nula.</p>
     *
     * @param codigoViaje identificador único del viaje.
     * @param origen      punto de recogida.
     * @param destino     punto de llegada.
     * @param tarifa      valor acordado en COP ({@code >= 0}).
     * @throws IllegalArgumentException si se incumple algún invariante.
     */
    public Viaje(String codigoViaje, String origen, String destino, double tarifa) {
        setCodigoViaje(codigoViaje);
        setOrigen(origen);
        setDestino(destino);
        setTarifa(tarifa);
        this.estado = EstadoViaje.SOLICITADO;
        this.fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        this.pago = null;
        this.calificaciones = new ArrayList<>();
    }

    /**
     * Transiciona el viaje de {@link EstadoViaje#SOLICITADO} a {@link EstadoViaje#ACEPTADO}.
     *
     * @return {@code true} si el cambio de estado fue válido.
     */
    public boolean aceptarViaje() {
        if (this.estado == EstadoViaje.SOLICITADO) {
            this.estado = EstadoViaje.ACEPTADO;
            return true;
        }
        return false;
    }

    /**
     * Inicia el recorrido del viaje únicamente si se encuentra en estado {@link EstadoViaje#ACEPTADO}.
     *
     * @return {@code true} si pasó a {@link EstadoViaje#EN_CURSO}.
     */
    public boolean iniciarViaje() {
        if (this.estado == EstadoViaje.ACEPTADO) {
            this.estado = EstadoViaje.EN_CURSO;
            return true;
        }
        return false;
    }

    /**
     * Finaliza el recorrido únicamente si el viaje está {@link EstadoViaje#EN_CURSO}.
     *
     * @return {@code true} si pasó a {@link EstadoViaje#FINALIZADO}.
     */
    public boolean finalizarViaje() {
        if (this.estado == EstadoViaje.EN_CURSO) {
            this.estado = EstadoViaje.FINALIZADO;
            return true;
        }
        return false;
    }

    /**
     * Cancela el viaje siempre que no se encuentre ya {@link EstadoViaje#FINALIZADO}
     * ni {@link EstadoViaje#CANCELADO}.
     *
     * @return {@code true} si el viaje fue cancelado.
     */
    public boolean cancelarViaje() {
        if (this.estado != EstadoViaje.FINALIZADO && this.estado != EstadoViaje.CANCELADO) {
            this.estado = EstadoViaje.CANCELADO;
            return true;
        }
        return false;
    }

    /**
     * Registra una calificación en el viaje respetando la multiplicidad {@code 0..2}
     * y evitando duplicados del mismo rol emisor.
     *
     * @param calificacion calificación no nula a agregar.
     * @return {@code true} si se agregó; {@code false} si es nula, excede el límite de 2
     *         o el rol emisor ya calificó este viaje.
     */
    public boolean agregarCalificacion(Calificacion calificacion) {
        if (calificacion == null || this.calificaciones.size() >= 2) {
            return false;
        }
        for (Calificacion existente : this.calificaciones) {
            if (existente.getRolEmisor().equalsIgnoreCase(calificacion.getRolEmisor())) {
                return false;
            }
        }
        this.calificaciones.add(calificacion);
        return true;
    }

    /**
     * Calcula el promedio de las calificaciones registradas en este viaje.
     *
     * @return promedio en {@code [1.0, 5.0]}, o {@code 0.0} si aún no tiene calificaciones.
     */
    public double calcularPromedioCalificaciones() {
        if (this.calificaciones.isEmpty()) {
            return 0.0;
        }
        double suma = 0.0;
        for (Calificacion c : this.calificaciones) {
            suma += c.getPuntaje();
        }
        return suma / this.calificaciones.size();
    }

    @Override
    public String generarTicketDigital() {
        String infoPago = (pago != null)
                ? String.format("%s (%s)", pago.getMetodo(), pago.getEstado())
                : "SIN PAGO REGISTRADO";
        String infoCalif = calificaciones.isEmpty()
                ? "Sin calificaciones"
                : String.format("%.2f / 5.0 (%d registro(s))", calcularPromedioCalificaciones(), calificaciones.size());
        return String.format(
                "==========================================%n"
                        + "       TUCANGO · TICKET DIGITAL DE VIAJE  %n"
                        + "       Universidad de la Amazonia         %n"
                        + "==========================================%n"
                        + " Código     : %s%n"
                        + " Fecha/Hora : %s%n"
                        + " Origen     : %s%n"
                        + " Destino    : %s%n"
                        + " Tarifa     : $%,.0f COP%n"
                        + " Estado     : %s%n"
                        + " Pago       : %s%n"
                        + " Calificac. : %s%n"
                        + "==========================================",
                codigoViaje, fechaHora, origen, destino, tarifa, estado, infoPago, infoCalif
        );
    }

    public String getCodigoViaje() {
        return codigoViaje;
    }

    /**
     * Asigna el código de viaje validando que no sea vacío.
     *
     * @param codigoViaje código único.
     * @throws IllegalArgumentException si es nulo o vacío.
     */
    public void setCodigoViaje(String codigoViaje) {
        if (codigoViaje == null || codigoViaje.trim().isEmpty()) {
            throw new IllegalArgumentException("El código del viaje no puede estar vacío.");
        }
        this.codigoViaje = codigoViaje.trim().toUpperCase();
    }

    public String getOrigen() {
        return origen;
    }

    /**
     * Asigna el punto de origen validando que no sea vacío.
     *
     * @param origen lugar de origen.
     * @throws IllegalArgumentException si es nulo o vacío.
     */
    public void setOrigen(String origen) {
        if (origen == null || origen.trim().isEmpty()) {
            throw new IllegalArgumentException("El origen del viaje no puede estar vacío.");
        }
        this.origen = origen.trim();
    }

    public String getDestino() {
        return destino;
    }

    /**
     * Asigna el punto de destino validando que no sea vacío.
     *
     * @param destino lugar de destino.
     * @throws IllegalArgumentException si es nulo o vacío.
     */
    public void setDestino(String destino) {
        if (destino == null || destino.trim().isEmpty()) {
            throw new IllegalArgumentException("El destino del viaje no puede estar vacío.");
        }
        this.destino = destino.trim();
    }

    public double getTarifa() {
        return tarifa;
    }

    /**
     * Actualiza la tarifa validando que sea finita y mayor o igual a cero.
     *
     * @param tarifa valor en COP ({@code >= 0}).
     * @throws IllegalArgumentException si es negativa, {@code NaN} o infinita.
     */
    public void setTarifa(double tarifa) {
        if (Double.isNaN(tarifa) || Double.isInfinite(tarifa) || tarifa < 0) {
            throw new IllegalArgumentException("La tarifa no puede ser negativa ni inválida.");
        }
        this.tarifa = tarifa;
    }

    public EstadoViaje getEstado() {
        return estado;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public Pago getPago() {
        return pago;
    }

    /**
     * Asocia un pago no nulo al viaje.
     *
     * @param pago objeto {@link Pago} no nulo.
     * @throws IllegalArgumentException si el pago es nulo.
     */
    public void setPago(Pago pago) {
        if (pago == null) {
            throw new IllegalArgumentException("El pago asociado al viaje no puede ser nulo.");
        }
        this.pago = pago;
    }

    /**
     * Retorna una copia defensiva de las calificaciones del viaje para proteger el encapsulamiento.
     *
     * @return copia nueva de la lista de calificaciones.
     */
    public ArrayList<Calificacion> getCalificaciones() {
        return new ArrayList<>(this.calificaciones);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s -> %s | $%,.0f COP | %s",
                codigoViaje, origen, destino, tarifa, estado);
    }
}
