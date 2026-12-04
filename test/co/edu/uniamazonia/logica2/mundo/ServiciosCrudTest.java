package co.edu.uniamazonia.logica2.mundo;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

class ServiciosCrudTest {

    @Test
    void servicioAutenticacionDebePrevenirDuplicadosAutenticarYEliminar() {
        ServicioAutenticacion auth = new ServicioAutenticacion();
        Estudiante e1 = new Estudiante("1001", "Laura", "312", "laura@uniamazonia.edu.co", "202401");
        Estudiante dupCorreo = new Estudiante("9999", "Otra", "313", "laura@uniamazonia.edu.co", "202402");
        Estudiante dupId = new Estudiante("1001", "Otra2", "314", "otra2@uniamazonia.edu.co", "202403");

        assertTrue(auth.registrarse(e1, "clave123"));
        assertFalse(auth.registrarse(dupCorreo, "clave123"), "No debe permitir correo duplicado");
        assertFalse(auth.registrarse(dupId, "clave123"), "No debe permitir identificación duplicada");

        assertNull(auth.iniciarSesion("laura@uniamazonia.edu.co", "erronea"));
        assertNotNull(auth.iniciarSesion("laura@uniamazonia.edu.co", "clave123"));
        assertTrue(auth.estaAutenticado("1001"));
        assertTrue(auth.cerrarSesion("1001"));
        assertFalse(auth.estaAutenticado("1001"));

        assertTrue(auth.eliminarUsuario("1001"));
        assertNull(auth.buscarPorIdentificacion("1001"));
        assertFalse(auth.eliminarUsuario("NO-EXISTE"));
    }

    @Test
    void servicioAutenticacionDebeFiltrarMotoristasConSoatVigente() {
        ServicioAutenticacion auth = new ServicioAutenticacion();
        Motorista ok = new Motorista("2001", "Carlos", "310", "carlos@tucango.co", true);
        ok.registrarMoto(new Moto("OK123A", "Yamaha", "FZ", 150, true, "SOAT-OK", true));

        Motorista vencido = new Motorista("2002", "Diego", "311", "diego@tucango.co", true);
        vencido.registrarMoto(new Moto("NO999Z", "Bajaj", "Boxer", 100, false, "SOAT-OLD", true));

        auth.registrarse(ok, "123");
        auth.registrarse(vencido, "123");

        ArrayList<Motorista> disponibles = auth.obtenerMotoristasDisponibles();
        assertEquals(1, disponibles.size());
        assertEquals("Carlos", disponibles.get(0).getNombre());
    }

    @Test
    void servicioReportesDebeCalcularTotalesPromediosFiltrarYEliminarSinDuplicados() {
        ServicioReportes rep = new ServicioReportes();
        Viaje v1 = new Viaje("HIST-01", "Porvenir", "Centro IDEMA", 2500);
        v1.agregarCalificacion(new Calificacion(5.0, "Top", "ESTUDIANTE"));
        Viaje v2 = new Viaje("HIST-02", "Porvenir", "Centro IDEMA", 3500);
        v2.agregarCalificacion(new Calificacion(4.0, "Bien", "ESTUDIANTE"));
        Viaje vCancelado = new Viaje("HIST-03", "Porvenir", "Juan XXIII", 4000);
        vCancelado.cancelarViaje();

        assertTrue(rep.registrarViaje(v1));
        assertFalse(rep.registrarViaje(new Viaje("hist-01", "X", "Y", 1000)), "No debe permitir código duplicado");
        assertTrue(rep.registrarViaje(v2));
        assertTrue(rep.registrarViaje(vCancelado));

        assertEquals(6000.0, rep.calcularTotalRecaudado(), 0.001, "Cancelados no suman al recaudo");
        assertEquals(3000.0, rep.calcularTarifaPromedio(), 0.001);
        assertEquals(4.5, rep.calcularPromedioGeneralCalificaciones(), 0.001);
        assertEquals(2, rep.consultarViajesPorDestino("Centro").size());
        assertEquals("HIST-02", rep.buscarViajePorCodigo("hist-02").getCodigoViaje());

        assertTrue(rep.eliminarViaje("HIST-03"));
        assertEquals(2, rep.getHistoricoViajes().size());
        assertFalse(rep.eliminarViaje("NO-EXISTE"));
        assertTrue(rep.generarReporteConsolidado(null).contains("Total recaudado"));
    }
}
