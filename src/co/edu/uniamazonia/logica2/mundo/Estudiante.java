package co.edu.uniamazonia.logica2.mundo;

import java.util.ArrayList;

/**
 * Modela a un estudiante universitario que solicita servicios de movilidad en TucanGo.
 *
 * <p>Hereda de {@link Persona}, gestiona su historial de viajes solicitados mediante un
 * {@link ArrayList} instanciado en el constructor y sobrescribe polimórficamente
 * {@link #obtenerRolDescriptivo()} y {@link #obtenerResumenPerfil()}.</p>
 */
public class Estudiante extends Persona {
    private String codigoEstudiantil;
    private ArrayList<Viaje> viajesSolicitados;

    /**
     * Construye un estudiante validando su código estudiantil e inicializando su lista de viajes.
     *
     * @param identificacion      cédula del estudiante.
     * @param nombre              nombre completo.
     * @param telefono            teléfono de contacto.
     * @param correoInstitucional correo institucional.
     * @param codigoEstudiantil   código estudiantil Uniamazonia (no vacío).
     * @throws IllegalArgumentException si algún dato es nulo o vacío.
     */
    public Estudiante(String identificacion, String nombre, String telefono,
                      String correoInstitucional, String codigoEstudiantil) {
        super(identificacion, nombre, telefono, correoInstitucional);
        setCodigoEstudiantil(codigoEstudiantil);
        this.viajesSolicitados = new ArrayList<>();
    }

    /**
     * Crea y registra un nuevo viaje solicitado por el estudiante.
     *
     * @param origen  sector de recogida.
     * @param destino sector de destino.
     * @param tarifa  tarifa acordada ({@code >= 0}).
     * @return el {@link Viaje} creado y almacenado en {@code viajesSolicitados}.
     * @throws IllegalArgumentException si los datos del viaje son inválidos.
     */
    public Viaje solicitarViaje(String origen, String destino, double tarifa) {
        String codigo = "VIA-" + String.format("%03d", this.viajesSolicitados.size() + 1)
                + "-" + getIdentificacion().substring(Math.max(0, getIdentificacion().length() - 3));
        Viaje nuevoViaje = new Viaje(codigo, origen, destino, tarifa);
        this.viajesSolicitados.add(nuevoViaje);
        return nuevoViaje;
    }

    /**
     * Registra un viaje ya construido en el historial del estudiante evitando códigos duplicados.
     *
     * @param viaje instancia de viaje no nula.
     * @return {@code true} si se agregó; {@code false} si es nulo o su código ya existe.
     */
    public boolean registrarViajeSolicitado(Viaje viaje) {
        if (viaje == null) {
            return false;
        }
        for (Viaje existente : this.viajesSolicitados) {
            if (existente.getCodigoViaje().equalsIgnoreCase(viaje.getCodigoViaje())) {
                return false;
            }
        }
        this.viajesSolicitados.add(viaje);
        return true;
    }

    /**
     * Marca la llegada segura finalizando el viaje con el código indicado si está en curso.
     *
     * @param codigoViaje código del viaje a finalizar.
     * @return {@code true} si se encontró y finalizó el viaje; {@code false} en caso contrario.
     */
    public boolean marcarLlegadaSegura(String codigoViaje) {
        if (codigoViaje == null || codigoViaje.trim().isEmpty()) {
            return false;
        }
        for (Viaje v : this.viajesSolicitados) {
            if (v.getCodigoViaje().equalsIgnoreCase(codigoViaje.trim())) {
                return v.finalizarViaje();
            }
        }
        return false;
    }

    /**
     * Elimina un viaje del historial del estudiante por su código.
     *
     * @param codigoViaje código del viaje a eliminar.
     * @return {@code true} si existía y fue eliminado.
     */
    public boolean eliminarViajeSolicitado(String codigoViaje) {
        if (codigoViaje == null || codigoViaje.trim().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.viajesSolicitados.size(); i++) {
            if (this.viajesSolicitados.get(i).getCodigoViaje().equalsIgnoreCase(codigoViaje.trim())) {
                this.viajesSolicitados.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public String obtenerRolDescriptivo() {
        return "ESTUDIANTE";
    }

    @Override
    public String obtenerResumenPerfil() {
        return String.format("[ESTUDIANTE] %s (Cód: %s) | Correo: %s | Viajes solicitados: %d",
                getNombre(), codigoEstudiantil, getCorreoInstitucional(), viajesSolicitados.size());
    }

    public String getCodigoEstudiantil() {
        return codigoEstudiantil;
    }

    /**
     * Asigna el código estudiantil validando que no sea nulo ni vacío.
     *
     * @param codigoEstudiantil código universitario.
     * @throws IllegalArgumentException si es nulo o vacío.
     */
    public void setCodigoEstudiantil(String codigoEstudiantil) {
        if (codigoEstudiantil == null || codigoEstudiantil.trim().isEmpty()) {
            throw new IllegalArgumentException("El código estudiantil no puede estar vacío.");
        }
        this.codigoEstudiantil = codigoEstudiantil.trim();
    }

    /**
     * Retorna una copia defensiva de los viajes solicitados.
     *
     * @return nueva instancia de {@link ArrayList} con los viajes del estudiante.
     */
    public ArrayList<Viaje> getViajesSolicitados() {
        return new ArrayList<>(this.viajesSolicitados);
    }
}
