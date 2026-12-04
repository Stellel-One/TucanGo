import { describe, it } from "node:test";
import assert from "node:assert/strict";
import { Estudiante } from "../../../../../../src/co/edu/uniamazonia/tucango/mundo/Estudiante.ts";
import { Motorista } from "../../../../../../src/co/edu/uniamazonia/tucango/mundo/Motorista.ts";
import { Moto } from "../../../../../../src/co/edu/uniamazonia/tucango/mundo/Moto.ts";
import { TucanGoFacade } from "../../../../../../src/co/edu/uniamazonia/tucango/mundo/TucanGoFacade.ts";
import { MetodoPago } from "../../../../../../src/co/edu/uniamazonia/tucango/mundo/Pago.ts";
import { AuthError, ValidacionError } from "../../../../../../src/co/edu/uniamazonia/tucango/mundo/ErroresAuth.ts";
import { validarPoliticaPassword, PasswordPolicyError } from "../../../../../../src/co/edu/uniamazonia/tucango/mundo/PasswordHasher.ts";
import { TarifaEstudiantilFija, TarifaPorKilometro } from "../../../../../../src/co/edu/uniamazonia/tucango/mundo/EstrategiaTarifa.ts";
import type { IGenerableTicket } from "../../../../../../src/co/edu/uniamazonia/tucango/mundo/IGenerableTicket.ts";

describe("TucanGo Web - Alineación Rúbrica Final (Ticket Digital, Eliminación y ValidacionError)", () => {
  it("Motorista.eliminarMoto elimina por placa y reasigna la siguiente moto activa", () => {
    const mot = new Motorista("2001", "Carlos Méndez", "3105551111", "c@uniamazonia.edu.co", true);
    mot.registrarMoto(new Moto("AAA-11A", "Yamaha", "FZ", 150, true, true, "SOAT-1"));
    mot.registrarMoto(new Moto("BBB-22B", "Honda", "CB125", 125, false, true, "SOAT-2"));

    assert.equal(mot.eliminarMoto("AAA-11A"), true);
    assert.equal(mot.motos.length, 1);
    assert.equal(mot.obtenerMotoActiva()?.placa, "BBB-22B");
    assert.equal(mot.eliminarMoto("NO-EXISTE"), false);
  });

  it("Viaje y Pago implementan IGenerableTicket y TucanGoFacade emite ticket y elimina viajes no en curso", () => {
    const facade = new TucanGoFacade();
    const est = new Estudiante("1001", "Camila Rivera", "3120001111", "c@uniamazonia.edu.co", "202610", "Ingeniería de Sistemas");
    const mot = new Motorista("2001", "Andrés Rojas", "3140002222", "a@uniamazonia.edu.co", true);
    mot.estadoAprobacion = "ACTIVO";
    mot.registrarMoto(new Moto("TUC-01A", "Suzuki", "GN125", 125, true, true, "SOAT-OK"));
    facade.registrarEstudiante(est);
    facade.registrarMotorista(mot);

    const viaje = facade.solicitarViaje("1001", "Sede Porvenir", "Centro IDEMA", 1.9, "estudiantil", MetodoPago.NEQUI);
    facade.aceptarViaje(viaje.codigoViaje, "2001");
    facade.iniciarViaje(viaje.codigoViaje, viaje.pinSeguridad);

    // No permite eliminar viaje EN_CURSO (lanza ValidacionError)
    assert.throws(() => facade.eliminarViaje(viaje.codigoViaje), ValidacionError);

    facade.finalizarViaje(viaje.codigoViaje);
    facade.calificarViaje(viaje.codigoViaje, 5, "Excelente", "1001");

    const ticketViaje: IGenerableTicket = viaje;
    const ticketPago: IGenerableTicket = viaje.pago;
    assert.ok(ticketViaje.generarTicketDigital().includes(viaje.codigoViaje));
    assert.ok(ticketPago.generarTicketDigital().includes("NEQUI"));
    assert.equal(viaje.calcularPromedioCalificaciones(), 5);

    const dto = facade.generarTicketDigitalViaje(viaje.codigoViaje);
    assert.equal(dto.codigoViaje, viaje.codigoViaje);
    assert.ok(dto.ticketViaje.includes("Sede Porvenir"));

    assert.equal(facade.eliminarViaje(viaje.codigoViaje), true);
    assert.equal(facade.eliminarViaje("NO-EXISTE"), false);
  });

  it("Auditoría final: tarifa fija $4.000, guard NaN, PasswordPolicyError 422, correo motorista y calificación única", () => {
    // 1. Tarifa plana estudiantil actualizada a $4.000 COP y guard contra NaN
    assert.equal(new TarifaEstudiantilFija().calcular(3.2, 3000), 4000);
    assert.equal(new TarifaPorKilometro().calcular(Number.NaN, 3000), 4200);

    // 2. PasswordPolicyError hereda de ValidacionError/AuthError (HTTP 422, no 500)
    try {
      validarPoliticaPassword("123");
      assert.fail("Debía rechazar contraseña débil");
    } catch (err) {
      assert.ok(err instanceof PasswordPolicyError);
      assert.ok(err instanceof ValidacionError);
      assert.ok(err instanceof AuthError);
      assert.equal(err.statusCode, 422);
    }

    // 3. Motorista puede actualizar su perfil con correo personal y no se permite doble calificación
    const facade = new TucanGoFacade();
    const est = new Estudiante("3001", "Laura Méndez", "3121112222", "l@uniamazonia.edu.co", "202611", "Derecho");
    const mot = new Motorista("4001", "Diego Castro", "3152223333", "diego@gmail.com", true);
    mot.estadoAprobacion = "ACTIVO";
    mot.registrarMoto(new Moto("XYZ-99A", "Bajaj", "Pulsar", 160, true, true, "SOAT-99"));
    facade.registrarEstudiante(est);
    facade.registrarMotorista(mot);

    facade.actualizarPerfilUsuario("motorista", "4001", { correoInstitucional: "diego.nuevo@hotmail.com" });
    assert.equal(mot.correoInstitucional, "diego.nuevo@hotmail.com");

    const viaje = facade.solicitarViaje("3001", "Sede Porvenir", "Centro IDEMA", 1.8, "estudiantil", MetodoPago.EFECTIVO);
    assert.equal(viaje.tarifa, 4000);
    facade.aceptarViaje(viaje.codigoViaje, "4001");
    facade.iniciarViaje(viaje.codigoViaje, viaje.pinSeguridad);
    facade.finalizarViaje(viaje.codigoViaje);
    facade.calificarViaje(viaje.codigoViaje, 5, "Excelente", "3001");
    assert.throws(() => facade.calificarViaje(viaje.codigoViaje, 4, "Duplicada", "3001"), ValidacionError);
  });
});
