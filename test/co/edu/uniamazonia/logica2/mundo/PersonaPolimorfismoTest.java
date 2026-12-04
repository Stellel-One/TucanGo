package co.edu.uniamazonia.logica2.mundo;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

class PersonaPolimorfismoTest {

    @Test
    void debeValidarInvariantesDePersonaYSubclases() {
        assertThrows(IllegalArgumentException.class, () ->
                new Estudiante("", "Ana", "3100000000", "ana@uniamazonia.edu.co", "202401"));
        assertThrows(IllegalArgumentException.class, () ->
                new Estudiante("1001", "Ana", "3100000000", "correo-invalido", "202401"));
        assertThrows(IllegalArgumentException.class, () ->
                new Estudiante("1001", "Ana", "3100000000", "ana@uniamazonia.edu.co", "   "));
        assertThrows(IllegalArgumentException.class, () ->
                new Administrador("900", "Admin", "310", "admin@uniamazonia.edu.co", null));
    }

    @Test
    void debeEjecutarPolimorfismoRealSobreArrayListDePersonas() {
        Estudiante est = new Estudiante("1001", "Camila Rivera", "3120001111", "c@uniamazonia.edu.co", "202410");
        Motorista mot = new Motorista("2002", "Carlos Méndez", "3200002222", "m@tucango.co", true);
        mot.registrarMoto(new Moto("KLM45G", "Yamaha", "FZ", 150, true, "SOAT-1", true));
        Administrador adm = new Administrador("3003", "Bienestar", "3100003333", "a@uniamazonia.edu.co",
                RolAdmin.BIENESTAR_UNIVERSITARIO);

        ArrayList<Persona> personas = new ArrayList<>();
        personas.add(est);
        personas.add(mot);
        personas.add(adm);

        assertEquals("ESTUDIANTE", personas.get(0).obtenerRolDescriptivo());
        assertEquals("MOTORISTA", personas.get(1).obtenerRolDescriptivo());
        assertEquals("ADMINISTRADOR_BIENESTAR_UNIVERSITARIO", personas.get(2).obtenerRolDescriptivo());

        assertTrue(personas.get(0).obtenerResumenPerfil().contains("[ESTUDIANTE]"));
        assertTrue(personas.get(1).obtenerResumenPerfil().contains("KLM45G"));
        assertTrue(personas.get(2).obtenerResumenPerfil().contains("[ADMINISTRADOR]"));

        String auditoria = adm.generarResumenAuditoria(personas);
        assertTrue(auditoria.contains("Camila Rivera"));
        assertTrue(auditoria.contains("Carlos Méndez"));
        assertTrue(auditoria.contains("Bienestar"));
    }

    @Test
    void gettersDeListasDebenRetornarCopiasDefensivas() {
        Estudiante est = new Estudiante("1001", "Camila", "312", "c@uniamazonia.edu.co", "202410");
        est.solicitarViaje("Porvenir", "Centro", 2500);
        ArrayList<Viaje> copia = est.getViajesSolicitados();
        copia.clear();
        assertEquals(1, est.getViajesSolicitados().size(), "Limpiar la copia externa no debe alterar el estado interno");
    }

    @Test
    void administradorColaboraConServicioReportesSinConsola() {
        Administrador adm = new Administrador("900", "Bienestar", "310", "a@uniamazonia.edu.co",
                RolAdmin.BIENESTAR_UNIVERSITARIO);
        ServicioReportes rep = new ServicioReportes();
        rep.registrarViaje(new Viaje("V-01", "Porvenir", "Centro", 3000));
        String texto = adm.consultarReportesDemanda(rep, new ArrayList<>());
        assertTrue(texto.contains("Bienestar"));
        assertTrue(texto.contains("REPORTE CONSOLIDADO"));
        assertThrows(IllegalArgumentException.class, () -> adm.consultarReportesDemanda(null, null));
    }
}
