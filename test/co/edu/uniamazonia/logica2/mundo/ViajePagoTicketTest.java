package co.edu.uniamazonia.logica2.mundo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ViajePagoTicketTest {

    @Test
    void viajeDebeCumplirMaquinaDeEstadosEstricta() {
        Viaje v = new Viaje("V-100", "Sede Porvenir", "Centro IDEMA", 2500);
        assertEquals(EstadoViaje.SOLICITADO, v.getEstado());
        assertFalse(v.iniciarViaje(), "No puede iniciar sin ser aceptado");
        assertFalse(v.finalizarViaje(), "No puede finalizar sin estar en curso");

        assertTrue(v.aceptarViaje());
        assertEquals(EstadoViaje.ACEPTADO, v.getEstado());
        assertTrue(v.iniciarViaje());
        assertEquals(EstadoViaje.EN_CURSO, v.getEstado());
        assertTrue(v.finalizarViaje());
        assertEquals(EstadoViaje.FINALIZADO, v.getEstado());
        assertFalse(v.cancelarViaje(), "No se puede cancelar un viaje ya finalizado");
    }

    @Test
    void calificacionDebeValidarRangoYEvitarDuplicadoPorRol() {
        assertThrows(IllegalArgumentException.class, () -> new Calificacion(0.5, "Mal", "ESTUDIANTE"));
        assertThrows(IllegalArgumentException.class, () -> new Calificacion(5.5, "Exceso", "ESTUDIANTE"));
        assertThrows(IllegalArgumentException.class, () -> new Calificacion(4.0, "Ok", ""));

        Viaje v = new Viaje("V-101", "Porvenir", "Centro", 2500);
        assertTrue(v.agregarCalificacion(new Calificacion(5.0, "Excelente", "ESTUDIANTE")));
        assertFalse(v.agregarCalificacion(new Calificacion(4.0, "Duplicada", "ESTUDIANTE")),
                "Un mismo rol no puede calificar dos veces el mismo viaje");
        assertTrue(v.agregarCalificacion(new Calificacion(4.0, "Buen pasajero", "MOTORISTA")));
        assertFalse(v.agregarCalificacion(new Calificacion(5.0, "Tercera", "ADMIN")),
                "Multiplicidad 0..2: máximo 2 calificaciones");
        assertEquals(4.5, v.calcularPromedioCalificaciones(), 0.001);
    }

    @Test
    void pagoNoDebeConfirmarseAntesDeQueElEstudiantePague() {
        Pago pago = new Pago(3000, MetodoPago.NEQUI);
        assertEquals(EstadoPago.PENDIENTE, pago.getEstado());
        assertFalse(pago.confirmarRecepcionMotorista(),
                "Motorista no puede confirmar recepción si estudiante no ha pagado");

        assertTrue(pago.registrarPagoEstudiante());
        assertEquals(EstadoPago.PAGADO_REPORTADO, pago.getEstado());
        assertTrue(pago.confirmarRecepcionMotorista());
        assertEquals(EstadoPago.CONFIRMADO_RECIBIDO, pago.getEstado());
        assertFalse(pago.confirmarRecepcionMotorista(), "No debe reconfirmar un pago ya confirmado");
    }

    @Test
    void viajeYPagoImplementanIGenerableTicketPolimorficamente() {
        Viaje viaje = new Viaje("V-200", "Sede Porvenir", "Juan XXIII", 3500);
        Pago pago = new Pago(3500, MetodoPago.EFECTIVO);
        pago.registrarPagoEstudiante();
        pago.confirmarRecepcionMotorista();
        viaje.setPago(pago);

        IGenerableTicket ticketViaje = viaje;
        IGenerableTicket ticketPago = pago;

        assertTrue(ticketViaje.generarTicketDigital().contains("V-200"));
        assertTrue(ticketViaje.generarTicketDigital().contains("Juan XXIII"));
        assertTrue(ticketPago.generarTicketDigital().contains("EFECTIVO"));
        assertTrue(ticketPago.generarTicketDigital().contains("CONFIRMADO_RECIBIDO"));
    }
}
