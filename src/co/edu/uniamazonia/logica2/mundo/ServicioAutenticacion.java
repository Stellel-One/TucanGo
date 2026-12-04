package co.edu.uniamazonia.logica2.mundo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Servicio de dominio encargado del registro sin duplicados, autenticación, control de sesiones
 * y administración polimórfica de usuarios ({@link Persona}).
 */
public class ServicioAutenticacion {
    private ArrayList<Persona> usuariosRegistrados;
    private Map<String, String> credenciales;
    private Map<String, Persona> sesionesActivas;

    /**
     * Inicializa de forma segura todas las colecciones internas para prevenir {@code NullPointerException}.
     */
    public ServicioAutenticacion() {
        this.usuariosRegistrados = new ArrayList<>();
        this.credenciales = new HashMap<>();
        this.sesionesActivas = new HashMap<>();
    }

    /**
     * Registra una nueva {@link Persona} evitando duplicados de correo institucional e identificación.
     *
     * @param persona  instancia de subclase de {@link Persona} no nula.
     * @param password contraseña de acceso no vacía.
     * @return {@code true} si se registró exitosamente; {@code false} si hay datos inválidos o duplicados.
     */
    public boolean registrarse(Persona persona, String password) {
        if (persona == null || password == null || password.trim().isEmpty()) {
            return false;
        }
        String correo = persona.getCorreoInstitucional().toLowerCase();
        if (this.credenciales.containsKey(correo)) {
            return false;
        }
        for (Persona existente : this.usuariosRegistrados) {
            if (existente.getIdentificacion().equalsIgnoreCase(persona.getIdentificacion())) {
                return false;
            }
        }
        this.usuariosRegistrados.add(persona);
        this.credenciales.put(correo, password);
        return true;
    }

    /**
     * Autentica a un usuario validando su correo institucional y contraseña.
     *
     * @param correo   correo registrado.
     * @param password contraseña ingresada.
     * @return la instancia de {@link Persona} autenticada, o {@code null} si las credenciales no coinciden.
     */
    public Persona iniciarSesion(String correo, String password) {
        if (correo == null || password == null) {
            return null;
        }
        String correoNorm = correo.trim().toLowerCase();
        String claveGuardada = this.credenciales.get(correoNorm);
        if (claveGuardada == null || !claveGuardada.equals(password)) {
            return null;
        }
        for (Persona p : this.usuariosRegistrados) {
            if (p.getCorreoInstitucional().equalsIgnoreCase(correoNorm)) {
                this.sesionesActivas.put(p.getIdentificacion(), p);
                return p;
            }
        }
        return null;
    }

    /**
     * Cierra la sesión activa asociada a una identificación.
     *
     * @param identificacion documento del usuario.
     * @return {@code true} si existía una sesión activa y fue cerrada.
     */
    public boolean cerrarSesion(String identificacion) {
        if (identificacion == null || identificacion.trim().isEmpty()) {
            return false;
        }
        return this.sesionesActivas.remove(identificacion.trim()) != null;
    }

    /**
     * Verifica si el usuario con la identificación dada mantiene una sesión activa.
     *
     * @param identificacion documento del usuario.
     * @return {@code true} si está autenticado.
     */
    public boolean estaAutenticado(String identificacion) {
        if (identificacion == null || identificacion.trim().isEmpty()) {
            return false;
        }
        return this.sesionesActivas.containsKey(identificacion.trim());
    }

    /**
     * Busca un usuario registrado por su identificación.
     *
     * @param identificacion documento a buscar.
     * @return la {@link Persona} encontrada, o {@code null} si no existe.
     */
    public Persona buscarPorIdentificacion(String identificacion) {
        if (identificacion == null || identificacion.trim().isEmpty()) {
            return null;
        }
        for (Persona p : this.usuariosRegistrados) {
            if (p.getIdentificacion().equalsIgnoreCase(identificacion.trim())) {
                return p;
            }
        }
        return null;
    }

    /**
     * Elimina un usuario registrado, sus credenciales y su sesión activa por identificación.
     *
     * @param identificacion documento del usuario a eliminar.
     * @return {@code true} si el usuario existía y fue eliminado.
     */
    public boolean eliminarUsuario(String identificacion) {
        if (identificacion == null || identificacion.trim().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.usuariosRegistrados.size(); i++) {
            Persona actual = this.usuariosRegistrados.get(i);
            if (actual.getIdentificacion().equalsIgnoreCase(identificacion.trim())) {
                this.usuariosRegistrados.remove(i);
                this.credenciales.remove(actual.getCorreoInstitucional().toLowerCase());
                this.sesionesActivas.remove(actual.getIdentificacion());
                return true;
            }
        }
        return false;
    }

    /**
     * Filtra y retorna todos los motoristas disponibles que cumplen con SOAT vigente.
     *
     * @return {@link ArrayList} de motoristas habilitados para recibir solicitudes.
     */
    public ArrayList<Motorista> obtenerMotoristasDisponibles() {
        ArrayList<Motorista> disponibles = new ArrayList<>();
        for (Persona p : this.usuariosRegistrados) {
            if (p instanceof Motorista) {
                Motorista m = (Motorista) p;
                if (m.isDisponible() && m.verificarDocumentos()) {
                    disponibles.add(m);
                }
            }
        }
        return disponibles;
    }

    /**
     * Recorre polimórficamente la colección {@code ArrayList<Persona>} invocando
     * {@link Persona#obtenerResumenPerfil()} por enlace dinámico.
     *
     * @return lista de perfiles formateados según la subclase real de cada instancia.
     */
    public ArrayList<String> listarPerfilesPolimorficos() {
        ArrayList<String> perfiles = new ArrayList<>();
        for (Persona p : this.usuariosRegistrados) {
            perfiles.add(p.obtenerResumenPerfil());
        }
        return perfiles;
    }

    /**
     * Retorna una copia defensiva de todos los usuarios registrados.
     *
     * @return nueva instancia de {@link ArrayList} con los usuarios.
     */
    public ArrayList<Persona> getUsuariosRegistrados() {
        return new ArrayList<>(this.usuariosRegistrados);
    }
}
