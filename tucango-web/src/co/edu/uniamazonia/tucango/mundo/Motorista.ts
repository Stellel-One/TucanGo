import { ValidacionError } from "./ErroresAuth.ts";
import { Persona } from "./Persona.ts";
import { Moto } from "./Moto.ts";
import { Coordenada } from "./Coordenada.ts";

export type EstadoAprobacionTucan = "PENDIENTE_APROBACION" | "ACTIVO" | "RECHAZADO";

export class Motorista extends Persona {
  private _disponible: boolean;
  private _motos: Moto[];
  private _ubicacionActual: Coordenada;
  private _direccionGrados: number;
  private _estadoAprobacion: EstadoAprobacionTucan;
  private _fotoRostroUrl: string;
  private _fotoMotoUrl: string;
  private _fotoSoatUrl: string;
  private _fotoLicenciaUrl: string;
  private _fotoCedulaUrl: string;
  private _numeroLicencia: string;
  private _compromisoAceptado: boolean;
  private _motivoRechazo?: string;
  private _fechaAprobacion?: Date;
  private _correoBienvenidaEnviado: boolean;

  constructor(
    identificacion: string,
    nombre: string,
    telefono: string,
    correoInstitucional: string,
    disponible: boolean = true,
    ubicacionActual?: Coordenada,
    direccionGrados: number = 0,
    passwordHash: string = "",
    debeCambiarPassword: boolean = false,
    estadoAprobacion: EstadoAprobacionTucan = "ACTIVO",
    fotoRostroUrl: string = "",
    fotoMotoUrl: string = "",
    fotoSoatUrl: string = "",
    fotoLicenciaUrl: string = "",
    compromisoAceptado: boolean = true,
    motivoRechazo?: string,
    fechaAprobacion?: Date,
    correoBienvenidaEnviado: boolean = false,
    fotoCedulaUrl: string = "",
    numeroLicencia: string = ""
  ) {
    super(identificacion, nombre, telefono, correoInstitucional, passwordHash, debeCambiarPassword);
    this._disponible = disponible;
    this._motos = [];
    this._ubicacionActual = ubicacionActual ?? new Coordenada(1.6185, -75.6065);
    this._direccionGrados = Number.isFinite(direccionGrados)
      ? ((Math.round(direccionGrados) % 360) + 360) % 360
      : 0;
    this._estadoAprobacion = estadoAprobacion;
    this._fotoRostroUrl = fotoRostroUrl;
    this._fotoMotoUrl = fotoMotoUrl;
    this._fotoSoatUrl = fotoSoatUrl;
    this._fotoLicenciaUrl = fotoLicenciaUrl;
    this._fotoCedulaUrl = fotoCedulaUrl;
    this._numeroLicencia = numeroLicencia;
    this._compromisoAceptado = compromisoAceptado;
    this._motivoRechazo = motivoRechazo;
    this._fechaAprobacion = fechaAprobacion;
    this._correoBienvenidaEnviado = correoBienvenidaEnviado;
  }

  public get disponible(): boolean {
    return this._disponible;
  }

  public set disponible(valor: boolean) {
    if (this._estadoAprobacion !== "ACTIVO" && valor) {
      throw new ValidacionError("Un Tucán no puede activarse si su estado no es ACTIVO y verificado por la administración.");
    }
    this._disponible = valor;
  }

  public get estadoAprobacion(): EstadoAprobacionTucan {
    return this._estadoAprobacion;
  }

  public set estadoAprobacion(valor: EstadoAprobacionTucan) {
    this._estadoAprobacion = valor;
  }

  public get fotoRostroUrl(): string {
    return this._fotoRostroUrl;
  }

  public set fotoRostroUrl(url: string) {
    this._fotoRostroUrl = url;
  }

  public get fotoMotoUrl(): string {
    return this._fotoMotoUrl;
  }

  public set fotoMotoUrl(url: string) {
    this._fotoMotoUrl = url;
  }

  public get fotoSoatUrl(): string {
    return this._fotoSoatUrl;
  }

  public set fotoSoatUrl(url: string) {
    this._fotoSoatUrl = url;
  }

  public get fotoLicenciaUrl(): string {
    return this._fotoLicenciaUrl;
  }

  public set fotoLicenciaUrl(url: string) {
    this._fotoLicenciaUrl = url;
  }

  public get fotoCedulaUrl(): string {
    return this._fotoCedulaUrl;
  }

  public set fotoCedulaUrl(url: string) {
    this._fotoCedulaUrl = url;
  }

  public get numeroLicencia(): string {
    return this._numeroLicencia;
  }

  public set numeroLicencia(valor: string) {
    this._numeroLicencia = (valor || "").trim();
  }

  public get compromisoAceptado(): boolean {
    return this._compromisoAceptado;
  }

  public set compromisoAceptado(valor: boolean) {
    this._compromisoAceptado = valor;
  }

  public get motivoRechazo(): string | undefined {
    return this._motivoRechazo;
  }

  public set motivoRechazo(motivo: string | undefined) {
    this._motivoRechazo = motivo;
  }

  public get fechaAprobacion(): Date | undefined {
    return this._fechaAprobacion;
  }

  public set fechaAprobacion(fecha: Date | undefined) {
    this._fechaAprobacion = fecha;
  }

  public get correoBienvenidaEnviado(): boolean {
    return this._correoBienvenidaEnviado;
  }

  public set correoBienvenidaEnviado(valor: boolean) {
    this._correoBienvenidaEnviado = valor;
  }

  public get motos(): readonly Moto[] {
    return [...this._motos];
  }

  public get ubicacionActual(): Coordenada {
    return this._ubicacionActual;
  }

  public get direccionGrados(): number {
    return this._direccionGrados;
  }

  public actualizarUbicacion(nuevaUbicacion: Coordenada, direccionGrados?: number): void {
    if (!nuevaUbicacion) {
      throw new ValidacionError("La nueva ubicación del motorista es obligatoria.");
    }
    if (direccionGrados !== undefined) {
      if (!Number.isFinite(direccionGrados) || direccionGrados < 0 || direccionGrados > 360) {
        throw new ValidacionError("La dirección en grados debe estar entre 0 y 360.");
      }
      this._direccionGrados = ((Math.round(direccionGrados) % 360) + 360) % 360;
    } else if (
      this._ubicacionActual.latitud !== nuevaUbicacion.latitud ||
      this._ubicacionActual.longitud !== nuevaUbicacion.longitud
    ) {
      this._direccionGrados = this._ubicacionActual.rumboHacia(nuevaUbicacion);
    }
    this._ubicacionActual = nuevaUbicacion;
  }

  public registrarMoto(moto: Moto): void {
    if (!moto) {
      throw new ValidacionError("La moto a registrar no puede ser nula.");
    }
    const existe = this._motos.some((m) => m.placa === moto.placa);
    if (existe) {
      throw new ValidacionError(`La moto con placa ${moto.placa} ya está registrada.`);
    }

    if (this._motos.length === 0) {
      moto.activa = true;
    }
    this._motos.push(moto);
  }

  public seleccionarMotoActiva(placa: string): boolean {
    if (!placa) return false;
    const encontrada = this._motos.some(
      (m) => m.placa.toUpperCase() === placa.trim().toUpperCase()
    );
    if (!encontrada) return false;

    for (const m of this._motos) {
      m.activa = m.placa.toUpperCase() === placa.trim().toUpperCase();
    }
    return true;
  }

  /**
   * Retorna la motocicleta actualmente activa del motorista.
   *
   * @returns instancia de {@link Moto} activa o `undefined` si no tiene ninguna.
   */
  public obtenerMotoActiva(): Moto | undefined {
    return this._motos.find((m) => m.activa);
  }

  /**
   * Elimina una motocicleta de la flota del motorista por su placa.
   * Si era la moto activa y quedan otras, activa automáticamente la primera disponible.
   *
   * @param placa placa del vehículo a eliminar.
   * @returns `true` si existía y fue eliminada; `false` en caso contrario.
   */
  public eliminarMoto(placa: string): boolean {
    if (!placa || !placa.trim()) return false;
    const norm = placa.trim().toUpperCase();
    const idx = this._motos.findIndex((m) => m.placa.toUpperCase() === norm);
    if (idx < 0) return false;
    const eraActiva = this._motos[idx].activa;
    this._motos.splice(idx, 1);
    if (eraActiva && this._motos.length > 0) {
      this._motos[0].activa = true;
    }
    return true;
  }

  public actualizarPerfil(datos: {
    nombre?: string;
    telefono?: string;
    correoInstitucional?: string;
    placa?: string;
    marca?: string;
    modelo?: string;
    cilindraje?: number;
    numeroSoat?: string;
    contactoEmergencia?: string;
    sedeFavorita?: string;
  }): void {
    this.actualizarDatosBasicos(
      datos.nombre ?? this.nombre,
      datos.telefono ?? this.telefono,
      datos.correoInstitucional ?? this.correoInstitucional,
      datos.contactoEmergencia,
      datos.sedeFavorita
    );
    const motoActiva = this.obtenerMotoActiva();
    if (motoActiva) {
      motoActiva.actualizarDatos({
        placa: datos.placa,
        marca: datos.marca,
        modelo: datos.modelo,
        cilindraje: datos.cilindraje,
        numeroSoat: datos.numeroSoat
      });
    }
  }

  public override obtenerRolApp(): "motorista" {
    return "motorista";
  }

  public override construirDetalle(): string {
    const moto = this.obtenerMotoActiva();
    return moto ? `${moto.marca} ${moto.modelo} · Placa ${moto.placa}` : "Motorista TucanGo";
  }

  public override obtenerRol(): string {
    return "MOTORISTA";
  }
}
