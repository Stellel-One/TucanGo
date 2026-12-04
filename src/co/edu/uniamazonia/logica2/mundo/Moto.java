package co.edu.uniamazonia.logica2.mundo;

/**
 * Representa una motocicleta registrada por un motorista dentro de la flota de TucanGo.
 *
 * <p>Invariantes: placa, marca, modelo y número de SOAT no vacíos; cilindraje estrictamente mayor que cero.</p>
 */
public class Moto {
    private String placa;
    private String marca;
    private String modelo;
    private int cilindraje;
    private boolean soatVigente;
    private String numeroSoat;
    private boolean activa;

    /**
     * Crea una motocicleta en estado inactivo por defecto.
     *
     * @param placa       placa única del vehículo.
     * @param marca       marca fabricante.
     * @param modelo      línea o modelo.
     * @param cilindraje  cilindraje en centímetros cúbicos (mayor que 0).
     * @param soatVigente indica si el SOAT está vigente.
     * @param numeroSoat  número de póliza SOAT.
     * @throws IllegalArgumentException si algún parámetro incumple los invariantes.
     */
    public Moto(String placa, String marca, String modelo, int cilindraje, boolean soatVigente, String numeroSoat) {
        this(placa, marca, modelo, cilindraje, soatVigente, numeroSoat, false);
    }

    /**
     * Crea una motocicleta especificando su estado inicial de activación.
     *
     * @param placa       placa única del vehículo.
     * @param marca       marca fabricante.
     * @param modelo      línea o modelo.
     * @param cilindraje  cilindraje en centímetros cúbicos (mayor que 0).
     * @param soatVigente indica si el SOAT está vigente.
     * @param numeroSoat  número de póliza SOAT.
     * @param activa      {@code true} si inicia como moto activa del motorista.
     * @throws IllegalArgumentException si algún parámetro incumple los invariantes.
     */
    public Moto(String placa, String marca, String modelo, int cilindraje,
                boolean soatVigente, String numeroSoat, boolean activa) {
        setPlaca(placa);
        setMarca(marca);
        setModelo(modelo);
        setCilindraje(cilindraje);
        this.soatVigente = soatVigente;
        setNumeroSoat(numeroSoat);
        this.activa = activa;
    }

    /**
     * Verifica si la motocicleta cumple el requisito legal de SOAT vigente.
     *
     * @return {@code true} si el SOAT está vigente.
     */
    public boolean validarSoatVigente() {
        return soatVigente;
    }

    public String getPlaca() {
        return placa;
    }

    /**
     * Asigna la placa normalizada en mayúsculas.
     *
     * @param placa placa no vacía.
     * @throws IllegalArgumentException si es nula o vacía.
     */
    public void setPlaca(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            throw new IllegalArgumentException("La placa de la motocicleta no puede estar vacía.");
        }
        this.placa = placa.trim().toUpperCase();
    }

    public String getMarca() {
        return marca;
    }

    /**
     * Asigna la marca validando que no sea vacía.
     *
     * @param marca marca no vacía.
     * @throws IllegalArgumentException si es nula o vacía.
     */
    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca de la motocicleta no puede estar vacía.");
        }
        this.marca = marca.trim();
    }

    public String getModelo() {
        return modelo;
    }

    /**
     * Asigna el modelo validando que no sea vacío.
     *
     * @param modelo modelo no vacío.
     * @throws IllegalArgumentException si es nulo o vacío.
     */
    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("El modelo de la motocicleta no puede estar vacío.");
        }
        this.modelo = modelo.trim();
    }

    public int getCilindraje() {
        return cilindraje;
    }

    /**
     * Asigna el cilindraje validando que sea estrictamente positivo.
     *
     * @param cilindraje valor en cc (&gt; 0).
     * @throws IllegalArgumentException si es menor o igual a cero.
     */
    public void setCilindraje(int cilindraje) {
        if (cilindraje <= 0) {
            throw new IllegalArgumentException("El cilindraje debe ser mayor a cero.");
        }
        this.cilindraje = cilindraje;
    }

    public boolean isSoatVigente() {
        return soatVigente;
    }

    public void setSoatVigente(boolean soatVigente) {
        this.soatVigente = soatVigente;
    }

    public String getNumeroSoat() {
        return numeroSoat;
    }

    /**
     * Asigna el número de póliza SOAT validando que no sea vacío.
     *
     * @param numeroSoat código de póliza.
     * @throws IllegalArgumentException si es nulo o vacío.
     */
    public void setNumeroSoat(String numeroSoat) {
        if (numeroSoat == null || numeroSoat.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de SOAT no puede estar vacío.");
        }
        this.numeroSoat = numeroSoat.trim().toUpperCase();
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    @Override
    public String toString() {
        return marca + " " + modelo + " (" + cilindraje + "cc) [" + placa + "] SOAT: "
                + (soatVigente ? "VIGENTE" : "VENCIDO") + (activa ? " [ACTIVA]" : "");
    }
}
