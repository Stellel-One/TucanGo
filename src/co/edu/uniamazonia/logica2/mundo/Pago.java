package co.edu.uniamazonia.logica2.mundo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Modela la liquidación y verificación bilateral de pago de un viaje en TucanGo.
 *
 * <p>Implementa {@link IGenerableTicket} para emitir comprobantes digitales de pago
 * y protege la máquina de estados: un motorista no puede confirmar la recepción
 * antes de que el estudiante reporte el pago.</p>
 */
public class Pago implements IGenerableTicket {
    private double valor;
    private MetodoPago metodo;
    private EstadoPago estado;
    private boolean pagadoPorEstudiante;
    private boolean confirmadoPorMotorista;
    private String fechaHora;

    /**
     * Crea un registro de pago en estado {@link EstadoPago#PENDIENTE}.
     *
     * <p><b>Precondiciones:</b> {@code valor >= 0} y finito; {@code metodo != null}.</p>
     * <p><b>Postcondición:</b> el pago inicia pendiente y sin confirmaciones.</p>
     *
     * @param valor  monto a pagar en pesos colombianos (COP).
     * @param metodo método de pago seleccionado.
     * @throws IllegalArgumentException si el valor es negativo/inválido o el método es nulo.
     */
    public Pago(double valor, MetodoPago metodo) {
        setValor(valor);
        setMetodo(metodo);
        this.estado = EstadoPago.PENDIENTE;
        this.pagadoPorEstudiante = false;
        this.confirmadoPorMotorista = false;
        this.fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    /**
     * Registra el pago efectuado por el estudiante cuando el estado es {@link EstadoPago#PENDIENTE}.
     *
     * @return {@code true} si se marcó como {@link EstadoPago#PAGADO_REPORTADO}; {@code false} en otro estado.
     */
    public boolean registrarPagoEstudiante() {
        if (this.estado == EstadoPago.PENDIENTE) {
            this.pagadoPorEstudiante = true;
            this.estado = EstadoPago.PAGADO_REPORTADO;
            return true;
        }
        return false;
    }

    /**
     * Confirma la recepción del dinero por parte del motorista.
     *
     * <p><b>Precondición de negocio:</b> el estudiante debe haber reportado previamente el pago
     * ({@code pagadoPorEstudiante == true} y {@code estado == EstadoPago.PAGADO_REPORTADO}).</p>
     *
     * @return {@code true} si la confirmación fue válida; {@code false} si el estudiante aún no ha pagado
     *         o si ya fue confirmado.
     */
    public boolean confirmarRecepcionMotorista() {
        if (this.pagadoPorEstudiante && this.estado == EstadoPago.PAGADO_REPORTADO) {
            this.confirmadoPorMotorista = true;
            this.estado = EstadoPago.CONFIRMADO_RECIBIDO;
            return true;
        }
        return false;
    }

    @Override
    public String generarTicketDigital() {
        String referencia = (metodo == MetodoPago.NEQUI)
                ? "NEQ-" + Math.abs((fechaHora + valor).hashCode() % 100000)
                : "EFECTIVO-DIRECTO";
        return String.format(
                "==========================================%n"
                        + "        COMPROBANTE DIGITAL DE PAGO       %n"
                        + "==========================================%n"
                        + " Valor      : $%,.0f COP%n"
                        + " Método     : %s%n"
                        + " Referencia : %s%n"
                        + " Estado     : %s%n"
                        + " Fecha/Hora : %s%n"
                        + "==========================================",
                valor, metodo, referencia, estado, fechaHora
        );
    }

    public double getValor() {
        return valor;
    }

    /**
     * Actualiza el valor del pago validando que sea finito y no negativo.
     *
     * @param valor monto en COP ({@code >= 0}).
     * @throws IllegalArgumentException si el valor es negativo, {@code NaN} o infinito.
     */
    public void setValor(double valor) {
        if (Double.isNaN(valor) || Double.isInfinite(valor) || valor < 0) {
            throw new IllegalArgumentException("El valor del pago no puede ser negativo ni inválido.");
        }
        this.valor = valor;
    }

    public MetodoPago getMetodo() {
        return metodo;
    }

    /**
     * Asigna el método de pago validando que no sea nulo.
     *
     * @param metodo método de pago.
     * @throws IllegalArgumentException si es nulo.
     */
    public void setMetodo(MetodoPago metodo) {
        if (metodo == null) {
            throw new IllegalArgumentException("El método de pago es obligatorio.");
        }
        this.metodo = metodo;
    }

    public EstadoPago getEstado() {
        return estado;
    }

    public boolean isPagadoPorEstudiante() {
        return pagadoPorEstudiante;
    }

    public boolean isConfirmadoPorMotorista() {
        return confirmadoPorMotorista;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    @Override
    public String toString() {
        return String.format("Pago{$%,.0f COP, %s, %s}", valor, metodo, estado);
    }
}
