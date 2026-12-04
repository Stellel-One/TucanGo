package co.edu.uniamazonia.logica2.mundo;

/**
 * Superclase abstracta que modela a cualquier actor humano del ecosistema TucanGo.
 *
 * <p>Aplica encapsulamiento estricto con atributos privados y define el contrato
 * polimórfico {@link #obtenerRolDescriptivo()} y {@link #obtenerResumenPerfil()}
 * que debe sobrescribir cada subclase ({@link Estudiante}, {@link Motorista},
 * {@link Administrador}).</p>
 */
public abstract class Persona {
    private String identificacion;
    private String nombre;
    private String telefono;
    private String correoInstitucional;

    /**
     * Construye una persona validando sus invariantes básicos de identidad.
     *
     * <p><b>Precondiciones:</b> todos los parámetros deben ser no nulos ni vacíos, y el correo
     * debe contener el carácter {@code @}.</p>
     * <p><b>Postcondición:</b> el objeto queda inicializado en un estado consistente.</p>
     *
     * @param identificacion      documento de identidad único.
     * @param nombre              nombre completo de la persona.
     * @param telefono            número de contacto.
     * @param correoInstitucional correo electrónico institucional o personal válido.
     * @throws IllegalArgumentException si algún dato incumple las precondiciones.
     */
    public Persona(String identificacion, String nombre, String telefono, String correoInstitucional) {
        setIdentificacion(identificacion);
        setNombre(nombre);
        setTelefono(telefono);
        setCorreoInstitucional(correoInstitucional);
    }

    /**
     * Retorna el nombre descriptivo del rol que desempeña la subclase.
     *
     * @return etiqueta del rol en el sistema.
     */
    public abstract String obtenerRolDescriptivo();

    /**
     * Retorna un resumen polimórfico del perfil del actor para listados y auditoría.
     *
     * @return cadena descriptiva con datos clave según la subclase.
     */
    public abstract String obtenerResumenPerfil();

    /**
     * Retorna la identificación única de la persona.
     *
     * @return número de identificación.
     */
    public String getIdentificacion() {
        return identificacion;
    }

    /**
     * Actualiza la identificación validando que no sea nula ni vacía.
     *
     * @param identificacion nueva identificación.
     * @throws IllegalArgumentException si es nula o vacía.
     */
    public void setIdentificacion(String identificacion) {
        if (identificacion == null || identificacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La identificación no puede estar vacía.");
        }
        this.identificacion = identificacion.trim();
    }

    /**
     * Retorna el nombre completo de la persona.
     *
     * @return nombre completo.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Actualiza el nombre validando que no sea nulo ni vacío.
     *
     * @param nombre nuevo nombre completo.
     * @throws IllegalArgumentException si es nulo o vacío.
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    /**
     * Retorna el teléfono de contacto.
     *
     * @return número de teléfono.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Actualiza el teléfono validando que no sea nulo ni vacío.
     *
     * @param telefono nuevo número de contacto.
     * @throws IllegalArgumentException si es nulo o vacío.
     */
    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío.");
        }
        this.telefono = telefono.trim();
    }

    /**
     * Retorna el correo institucional registrado.
     *
     * @return correo electrónico.
     */
    public String getCorreoInstitucional() {
        return correoInstitucional;
    }

    /**
     * Actualiza el correo electrónico validando formato básico con {@code @}.
     *
     * @param correoInstitucional nuevo correo electrónico.
     * @throws IllegalArgumentException si es nulo, vacío o no contiene {@code @}.
     */
    public void setCorreoInstitucional(String correoInstitucional) {
        if (correoInstitucional == null || correoInstitucional.trim().isEmpty()
                || !correoInstitucional.contains("@")) {
            throw new IllegalArgumentException("El correo institucional debe ser válido y contener '@'.");
        }
        this.correoInstitucional = correoInstitucional.trim().toLowerCase();
    }

    @Override
    public String toString() {
        return obtenerRolDescriptivo() + "{"
                + "id='" + identificacion + '\''
                + ", nombre='" + nombre + '\''
                + ", correo='" + correoInstitucional + '\''
                + '}';
    }
}
