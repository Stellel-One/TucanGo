package co.edu.uniamazonia.logica2.mundo;

import java.util.ArrayList;

/**
 * Modela a un conductor ("Tucán") verificado que presta el servicio de movilidad en motocicleta.
 *
 * <p>Hereda de {@link Persona}, administra su flota de motocicletas sin placas duplicadas en un
 * {@link ArrayList}, mantiene la invariante de una única moto activa y registra los viajes atendidos.</p>
 */
public class Motorista extends Persona {
    private boolean disponible;
    private ArrayList<Moto> motos;
    private ArrayList<Viaje> viajesAtendidos;

    /**
     * Crea un motorista disponible por defecto con colecciones inicializadas.
     *
     * @param identificacion      cédula del motorista.
     * @param nombre              nombre completo.
     * @param telefono            teléfono de contacto.
     * @param correoInstitucional correo registrado.
     */
    public Motorista(String identificacion, String nombre, String telefono, String correoInstitucional) {
        this(identificacion, nombre, telefono, correoInstitucional, true);
    }

    /**
     * Crea un motorista indicando su disponibilidad inicial.
     *
     * @param identificacion      cédula del motorista.
     * @param nombre              nombre completo.
     * @param telefono            teléfono de contacto.
     * @param correoInstitucional correo registrado.
     * @param disponible          estado inicial de disponibilidad.
     */
    public Motorista(String identificacion, String nombre, String telefono,
                     String correoInstitucional, boolean disponible) {
        super(identificacion, nombre, telefono, correoInstitucional);
        this.disponible = disponible;
        this.motos = new ArrayList<>();
        this.viajesAtendidos = new ArrayList<>();
    }

    /**
     * Registra una nueva motocicleta evitando placas duplicadas y manteniendo solo una moto activa.
     *
     * @param moto instancia de {@link Moto} no nula.
     * @return {@code true} si se registró; {@code false} si es nula o la placa ya existe en su flota.
     */
    public boolean registrarMoto(Moto moto) {
        if (moto == null) {
            return false;
        }
        for (Moto existente : this.motos) {
            if (existente.getPlaca().equalsIgnoreCase(moto.getPlaca())) {
                return false;
            }
        }
        if (this.motos.isEmpty()) {
            moto.setActiva(true);
        } else if (moto.isActiva()) {
            for (Moto existente : this.motos) {
                existente.setActiva(false);
            }
        }
        this.motos.add(moto);
        return true;
    }

    /**
     * Elimina una motocicleta de la flota del motorista por su placa.
     *
     * <p><b>Postcondición:</b> si se eliminó la moto activa y quedan otras motos, activa automáticamente
     * la primera disponible para mantener la consistencia de la flota.</p>
     *
     * @param placa placa de la motocicleta a eliminar.
     * @return {@code true} si existía y fue eliminada; {@code false} en caso contrario.
     */
    public boolean eliminarMoto(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.motos.size(); i++) {
            Moto actual = this.motos.get(i);
            if (actual.getPlaca().equalsIgnoreCase(placa.trim())) {
                boolean eraActiva = actual.isActiva();
                this.motos.remove(i);
                if (eraActiva && !this.motos.isEmpty()) {
                    this.motos.get(0).setActiva(true);
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Selecciona como activa la motocicleta cuya placa coincida, desactivando las demás.
     *
     * @param placa placa de la moto a activar.
     * @return {@code true} si la placa fue encontrada y activada.
     */
    public boolean seleccionarMotoActiva(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            return false;
        }
        boolean encontrada = false;
        for (Moto m : this.motos) {
            if (m.getPlaca().equalsIgnoreCase(placa.trim())) {
                encontrada = true;
                break;
            }
        }
        if (!encontrada) {
            return false;
        }
        for (Moto m : this.motos) {
            m.setActiva(m.getPlaca().equalsIgnoreCase(placa.trim()));
        }
        return true;
    }

    /**
     * Obtiene la motocicleta actualmente activa del motorista.
     *
     * @return instancia de {@link Moto} activa, o {@code null} si no tiene ninguna.
     */
    public Moto obtenerMotoActiva() {
        for (Moto m : this.motos) {
            if (m.isActiva()) {
                return m;
            }
        }
        return null;
    }

    /**
     * Verifica si el motorista cuenta con una moto activa con SOAT vigente.
     *
     * @return {@code true} si cumple las condiciones legales para operar.
     */
    public boolean verificarDocumentos() {
        Moto activa = obtenerMotoActiva();
        return activa != null && activa.validarSoatVigente();
    }

    /**
     * Acepta un viaje solicitado si el motorista está disponible y con documentos vigentes.
     *
     * @param viaje viaje en estado {@link EstadoViaje#SOLICITADO}.
     * @return {@code true} si el viaje fue aceptado y registrado en {@code viajesAtendidos}.
     */
    public boolean aceptarViaje(Viaje viaje) {
        if (viaje == null || !this.disponible || !verificarDocumentos()) {
            return false;
        }
        if (!viaje.aceptarViaje()) {
            return false;
        }
        for (Viaje existente : this.viajesAtendidos) {
            if (existente.getCodigoViaje().equalsIgnoreCase(viaje.getCodigoViaje())) {
                return true;
            }
        }
        this.viajesAtendidos.add(viaje);
        return true;
    }

    @Override
    public String obtenerRolDescriptivo() {
        return "MOTORISTA";
    }

    @Override
    public String obtenerResumenPerfil() {
        Moto activa = obtenerMotoActiva();
        String infoMoto = (activa != null)
                ? activa.getPlaca() + " (" + (activa.validarSoatVigente() ? "SOAT OK" : "SOAT VENCIDO") + ")"
                : "Sin moto";
        return String.format("[MOTORISTA] %s | Estado: %s | Moto activa: %s | Flota: %d | Viajes: %d",
                getNombre(), disponible ? "Disponible" : "Ocupado", infoMoto, motos.size(), viajesAtendidos.size());
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    /**
     * Retorna una copia defensiva de la flota de motocicletas.
     *
     * @return nueva instancia de {@link ArrayList} con las motos del motorista.
     */
    public ArrayList<Moto> getMotos() {
        return new ArrayList<>(this.motos);
    }

    /**
     * Retorna una copia defensiva de los viajes atendidos.
     *
     * @return nueva instancia de {@link ArrayList} con los viajes atendidos.
     */
    public ArrayList<Viaje> getViajesAtendidos() {
        return new ArrayList<>(this.viajesAtendidos);
    }
}
