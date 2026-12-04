export type TipoEventoDominio =
  | "VIAJE_SOLICITADO"
  | "VIAJE_ACEPTADO"
  | "VIAJE_INICIADO"
  | "VIAJE_FINALIZADO"
  | "VIAJE_CANCELADO"
  | "VIAJE_CALIFICADO"
  | "LLEGADA_SEGURA_CONFIRMADA"
  | "ESTUDIANTE_REGISTRADO"
  | "MOTORISTA_REGISTRADO"
  | "USUARIO_AUTENTICADO"
  | "MOTORISTA_DISPONIBILIDAD_CAMBIADA"
  | "UBICACION_MOTORISTA_ACTUALIZADA"
  | "TRACKING_VIAJE_ACTUALIZADO"
  | "PERFIL_ACTUALIZADO"
  | "UBICACION_FRECUENTE_ACTUALIZADA"
  | "PASSWORD_CAMBIADO"
  | "TUCAN_APROBADO"
  | "TUCAN_RECHAZADO";

export interface EventoDominio {
  tipo: TipoEventoDominio;
  timestamp: string;
  payload: Record<string, unknown>;
}

export type ListenerEventoDominio = (evento: EventoDominio) => void;

/**
 * Bus de eventos de dominio (Patrón Observer) libre de acoplamiento a consola o HTTP.
 */
export class EventBus {
  private _suscriptores: Set<ListenerEventoDominio> = new Set();

  /**
   * Suscribe un listener a los eventos del dominio.
   *
   * @param listener función receptora de eventos.
   * @returns función para cancelar la suscripción.
   */
  public suscribir(listener: ListenerEventoDominio): () => void {
    this._suscriptores.add(listener);
    return () => {
      this._suscriptores.delete(listener);
    };
  }

  /**
   * Publica un evento a todos los suscriptores protegiendo el bus ante fallos aislados.
   *
   * @param evento evento de dominio a difundir.
   */
  public publicar(evento: EventoDominio): void {
    for (const listener of this._suscriptores) {
      try {
        listener(evento);
      } catch {
        // Un fallo en un suscriptor no interrumpe la difusión al resto del dominio.
      }
    }
  }
}
