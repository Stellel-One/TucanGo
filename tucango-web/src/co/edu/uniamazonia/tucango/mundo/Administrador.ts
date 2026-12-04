import { Persona } from "./Persona.ts";

/**
 * Modela a un administrador o auditor institucional del ecosistema TucanGo.
 * Hereda de {@link Persona} y sobrescribe su perfil y rol operativo.
 */
export class Administrador extends Persona {
  private _cargo: string;

  constructor(
    identificacion: string,
    nombre: string,
    telefono: string,
    correoInstitucional: string,
    cargo: string = "Supervisión General TucanGo",
    passwordHash: string = "",
    debeCambiarPassword: boolean = false
  ) {
    super(identificacion, nombre, telefono, correoInstitucional, passwordHash, debeCambiarPassword);
    this._cargo = cargo.trim();
  }

  public get cargo(): string {
    return this._cargo;
  }

  public actualizarPerfil(datos: {
    nombre?: string;
    telefono?: string;
    correoInstitucional?: string;
    cargo?: string;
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
    if (datos.cargo !== undefined && datos.cargo.trim().length > 0) {
      this._cargo = datos.cargo.trim();
    }
  }

  public override obtenerRolApp(): "admin" {
    return "admin";
  }

  public get esAuditorInstitucional(): boolean {
    const c = this._cargo.toLowerCase();
    return c.includes("auditor") || c.includes("rectoria") || c.includes("bienestar");
  }

  public puedeGestionarFlota(): boolean {
    return !this.esAuditorInstitucional;
  }

  public override construirDetalle(): string {
    return `ADMIN · ${this._cargo}`;
  }

  public override obtenerRol(): string {
    return "ADMIN";
  }
}
