package co.edu.uniamazonia.logica2.mundo;

import java.util.ArrayList;

/**
 * Modela a un administrador institucional (Bienestar Universitario o Desarrollador).
 *
 * <p>Hereda de {@link Persona} y colabora con {@link ServicioReportes} sin acoplarse a la consola
 * (todos sus métodos retornan cadenas procesadas en lugar de usar {@code System.out.println}).</p>
 */
public class Administrador extends Persona {
    private RolAdmin rol;

    /**
     * Construye un administrador validando que el rol administrativo no sea nulo.
     *
     * @param identificacion      documento de identidad.
     * @param nombre              nombre completo.
     * @param telefono            teléfono institucional.
     * @param correoInstitucional correo institucional.
     * @param rol                 rol administrativo ({@link RolAdmin}).
     * @throws IllegalArgumentException si el rol o algún dato base es inválido.
     */
    public Administrador(String identificacion, String nombre, String telefono,
                         String correoInstitucional, RolAdmin rol) {
        super(identificacion, nombre, telefono, correoInstitucional);
        setRol(rol);
    }

    /**
     * Consulta y retorna el reporte consolidado de demanda del campus a través de {@link ServicioReportes}.
     *
     * @param servicioReportes servicio de reportes no nulo.
     * @param usuarios         colección de personas registradas para auditar cobertura de flota.
     * @return reporte consolidado en texto plano listo para mostrarse en la interfaz.
     * @throws IllegalArgumentException si {@code servicioReportes} es nulo.
     */
    public String consultarReportesDemanda(ServicioReportes servicioReportes, ArrayList<Persona> usuarios) {
        if (servicioReportes == null) {
            throw new IllegalArgumentException("El servicio de reportes no puede ser nulo.");
        }
        return "Autorizado por: " + getNombre() + " (" + rol + ")\n"
                + servicioReportes.generarReporteConsolidado(usuarios);
    }

    /**
     * Genera un resumen polimórfico de auditoría recorriendo todos los usuarios del ecosistema.
     *
     * @param usuarios lista polimórfica de {@link Persona}.
     * @return listado formateado invocando {@link Persona#obtenerResumenPerfil()} por enlace dinámico.
     */
    public String generarResumenAuditoria(ArrayList<Persona> usuarios) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== AUDITORÍA DE USUARIOS (").append(rol).append(") ===\n");
        if (usuarios == null || usuarios.isEmpty()) {
            sb.append("No existen usuarios registrados.\n");
            return sb.toString();
        }
        for (Persona persona : usuarios) {
            sb.append(" - ").append(persona.obtenerResumenPerfil()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String obtenerRolDescriptivo() {
        return "ADMINISTRADOR_" + rol.name();
    }

    @Override
    public String obtenerResumenPerfil() {
        return String.format("[ADMINISTRADOR] %s | Rol: %s | Correo: %s",
                getNombre(), rol, getCorreoInstitucional());
    }

    public RolAdmin getRol() {
        return rol;
    }

    /**
     * Asigna el rol administrativo validando que no sea nulo.
     *
     * @param rol rol administrativo.
     * @throws IllegalArgumentException si es nulo.
     */
    public void setRol(RolAdmin rol) {
        if (rol == null) {
            throw new IllegalArgumentException("El rol administrativo no puede ser nulo.");
        }
        this.rol = rol;
    }
}
