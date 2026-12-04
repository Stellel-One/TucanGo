package co.edu.uniamazonia.logica2.mundo;

/**
 * Contrato para entidades del dominio capaces de emitir un comprobante o ticket digital.
 *
 * <p>Permite tratar polimórficamente viajes y pagos al generar comprobantes de consola
 * o auditoría sin acoplar la lógica de negocio a {@code System.out}.</p>
 */
public interface IGenerableTicket {

    /**
     * Construye la representación textual formateada del ticket digital.
     *
     * <p><b>Postcondición:</b> retorna una cadena no nula y no vacía con el detalle
     * verificable de la transacción o servicio.</p>
     *
     * @return texto formateado del ticket digital.
     */
    String generarTicketDigital();
}
