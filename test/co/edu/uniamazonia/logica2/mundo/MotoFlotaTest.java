package co.edu.uniamazonia.logica2.mundo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MotoFlotaTest {

    @Test
    void motoDebeValidarInvariantesDePlacaCilindrajeYSoat() {
        assertThrows(IllegalArgumentException.class, () ->
                new Moto("", "Yamaha", "FZ", 150, true, "SOAT-1"));
        assertThrows(IllegalArgumentException.class, () ->
                new Moto("ABC12D", "Yamaha", "FZ", 0, true, "SOAT-1"));
        assertThrows(IllegalArgumentException.class, () ->
                new Moto("ABC12D", "Yamaha", "FZ", -125, true, "SOAT-1"));
        assertThrows(IllegalArgumentException.class, () ->
                new Moto("ABC12D", "Yamaha", "FZ", 150, true, "  "));

        Moto moto = new Moto("abc12d", "Yamaha", "FZ 2.0", 150, true, "soat-99");
        assertEquals("ABC12D", moto.getPlaca());
        assertEquals("SOAT-99", moto.getNumeroSoat());
        assertTrue(moto.validarSoatVigente());
    }

    @Test
    void motoristaDebePrevenirPlacasDuplicadasYMantenerUnaSolaMotoActiva() {
        Motorista mot = new Motorista("2001", "Andrés", "311", "a@tucango.co");
        Moto m1 = new Moto("AAA11A", "Honda", "CB125", 125, true, "S-1");
        Moto m2 = new Moto("BBB22B", "Suzuki", "GN125", 125, true, "S-2", true);
        Moto dup = new Moto("aaa11a", "Otra", "Modelo", 150, true, "S-3");

        assertTrue(mot.registrarMoto(m1));
        assertTrue(m1.isActiva());
        assertFalse(mot.registrarMoto(dup), "No debe permitir placas duplicadas");

        assertTrue(mot.registrarMoto(m2));
        assertFalse(m1.isActiva(), "Al registrar m2 activa, m1 debe desactivarse");
        assertTrue(m2.isActiva());
        assertEquals("BBB22B", mot.obtenerMotoActiva().getPlaca());
    }

    @Test
    void eliminarMotoActivaDebeReasignarActivaYOtroEliminadoFalla() {
        Motorista mot = new Motorista("2001", "Andrés", "311", "a@tucango.co");
        mot.registrarMoto(new Moto("AAA11A", "Honda", "CB125", 125, true, "S-1", true));
        mot.registrarMoto(new Moto("BBB22B", "Suzuki", "GN125", 125, true, "S-2", false));

        assertTrue(mot.eliminarMoto("AAA11A"));
        assertEquals(1, mot.getMotos().size());
        assertEquals("BBB22B", mot.obtenerMotoActiva().getPlaca());
        assertFalse(mot.eliminarMoto("NO-EXISTE"));
    }
}
