/**
 * Contrato del dominio para entidades capaces de generar un ticket o comprobante digital.
 *
 * Permite tratar polimórficamente viajes y pagos sin acoplar la capa `.mundo`
 * a la consola ni al servidor HTTP.
 */
export interface IGenerableTicket {
  /**
   * Construye el comprobante digital formateado de la transacción o servicio.
   *
   * @returns texto estructurado del ticket digital.
   */
  generarTicketDigital(): string;
}
