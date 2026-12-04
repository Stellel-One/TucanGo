package co.edu.uniamazonia.logica2.mundo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Servicio analítico del dominio que gestiona el histórico de viajes en un {@link ArrayList}
 * con operaciones CRUD sin duplicados, búsquedas, filtros, cálculos financieros y reportes consolidados.
 */
public class ServicioReportes {
    private ArrayList<Viaje> historicoViajes;

    /**
     * Inicializa el servicio con un histórico vacío seguro contra {@code NullPointerException}.
     */
    public ServicioReportes() {
        this.historicoViajes = new ArrayList<>();
    }

    /**
     * Inicializa el servicio copiando de forma defensiva una colección existente de viajes.
     *
     * @param viajesIniciales lista inicial de viajes (puede ser nula).
     */
    public ServicioReportes(ArrayList<Viaje> viajesIniciales) {
        this.historicoViajes = new ArrayList<>();
        if (viajesIniciales != null) {
            for (Viaje v : viajesIniciales) {
                registrarViaje(v);
            }
        }
    }

    /**
     * Registra un viaje en el histórico evitando códigos duplicados.
     *
     * @param viaje instancia de {@link Viaje} no nula.
     * @return {@code true} si se registró; {@code false} si es nulo o su código ya existe.
     */
    public boolean registrarViaje(Viaje viaje) {
        if (viaje == null) {
            return false;
        }
        for (Viaje existente : this.historicoViajes) {
            if (existente.getCodigoViaje().equalsIgnoreCase(viaje.getCodigoViaje())) {
                return false;
            }
        }
        this.historicoViajes.add(viaje);
        return true;
    }

    /**
     * Elimina un viaje del histórico por su código único.
     *
     * @param codigoViaje código del viaje a eliminar.
     * @return {@code true} si existía y fue eliminado.
     */
    public boolean eliminarViaje(String codigoViaje) {
        if (codigoViaje == null || codigoViaje.trim().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.historicoViajes.size(); i++) {
            if (this.historicoViajes.get(i).getCodigoViaje().equalsIgnoreCase(codigoViaje.trim())) {
                this.historicoViajes.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Busca un viaje exacto por su código único.
     *
     * @param codigoViaje código del viaje.
     * @return el {@link Viaje} encontrado, o {@code null} si no existe.
     */
    public Viaje buscarViajePorCodigo(String codigoViaje) {
        if (codigoViaje == null || codigoViaje.trim().isEmpty()) {
            return null;
        }
        for (Viaje v : this.historicoViajes) {
            if (v.getCodigoViaje().equalsIgnoreCase(codigoViaje.trim())) {
                return v;
            }
        }
        return null;
    }

    /**
     * Filtra los viajes cuyo destino contenga el texto indicado (insensible a mayúsculas).
     *
     * @param destino texto o sector a consultar.
     * @return lista con los viajes coincidentes.
     */
    public ArrayList<Viaje> consultarViajesPorDestino(String destino) {
        ArrayList<Viaje> resultado = new ArrayList<>();
        if (destino == null || destino.trim().isEmpty()) {
            return resultado;
        }
        String filtro = destino.trim().toLowerCase();
        for (Viaje v : this.historicoViajes) {
            if (v.getDestino().toLowerCase().contains(filtro)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    /**
     * Retorna los destinos ordenados de mayor a menor frecuencia de solicitud.
     *
     * @return lista ordenada de destinos frecuentes.
     */
    public ArrayList<String> obtenerTopDestinosFrecuentes() {
        Map<String, Integer> conteo = new HashMap<>();
        for (Viaje v : this.historicoViajes) {
            conteo.put(v.getDestino(), conteo.getOrDefault(v.getDestino(), 0) + 1);
        }
        List<Map.Entry<String, Integer>> entradas = new ArrayList<>(conteo.entrySet());
        entradas.sort((a, b) -> {
            int cmp = b.getValue().compareTo(a.getValue());
            return cmp != 0 ? cmp : a.getKey().compareToIgnoreCase(b.getKey());
        });
        ArrayList<String> top = new ArrayList<>();
        for (Map.Entry<String, Integer> e : entradas) {
            top.add(e.getKey() + " (" + e.getValue() + ")");
        }
        return top;
    }

    /**
     * Calcula el porcentaje de demanda de un sector sobre el total de viajes históricos.
     *
     * @param sector nombre del sector o barrio.
     * @return porcentaje entre {@code 0.0} y {@code 100.0}.
     */
    public double calcularPorcentajeDemandaSector(String sector) {
        if (this.historicoViajes.isEmpty() || sector == null || sector.trim().isEmpty()) {
            return 0.0;
        }
        int coincidencias = consultarViajesPorDestino(sector).size();
        return (coincidencias * 100.0) / this.historicoViajes.size();
    }

    /**
     * Calcula el total recaudado considerando viajes no cancelados.
     *
     * @return suma de tarifas en COP.
     */
    public double calcularTotalRecaudado() {
        double total = 0.0;
        for (Viaje v : this.historicoViajes) {
            if (v.getEstado() != EstadoViaje.CANCELADO) {
                total += v.getTarifa();
            }
        }
        return total;
    }

    /**
     * Calcula la tarifa promedio de los viajes válidos (no cancelados).
     *
     * @return tarifa promedio en COP, o {@code 0.0} si no hay viajes válidos.
     */
    public double calcularTarifaPromedio() {
        double suma = 0.0;
        int validos = 0;
        for (Viaje v : this.historicoViajes) {
            if (v.getEstado() != EstadoViaje.CANCELADO) {
                suma += v.getTarifa();
                validos++;
            }
        }
        return validos == 0 ? 0.0 : suma / validos;
    }

    /**
     * Calcula el promedio general de todas las calificaciones registradas en el histórico.
     *
     * @return promedio global en {@code [1.0, 5.0]}, o {@code 0.0} si no hay calificaciones.
     */
    public double calcularPromedioGeneralCalificaciones() {
        double suma = 0.0;
        int totalCalif = 0;
        for (Viaje v : this.historicoViajes) {
            for (Calificacion c : v.getCalificaciones()) {
                suma += c.getPuntaje();
                totalCalif++;
            }
        }
        return totalCalif == 0 ? 0.0 : suma / totalCalif;
    }

    /**
     * Genera el reporte consolidado de operación, finanzas, demanda y cumplimiento SOAT.
     *
     * @param usuarios colección de personas para resumir cumplimiento de flota (puede ser nula).
     * @return texto formateado del reporte consolidado.
     */
    public String generarReporteConsolidado(ArrayList<Persona> usuarios) {
        int motoristasTotales = 0;
        int motoristasSoatOk = 0;
        if (usuarios != null) {
            for (Persona p : usuarios) {
                if (p instanceof Motorista) {
                    motoristasTotales++;
                    if (((Motorista) p).verificarDocumentos()) {
                        motoristasSoatOk++;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("==================================================\n");
        sb.append("      TUCANGO · REPORTE CONSOLIDADO DEL CAMPUS    \n");
        sb.append("==================================================\n");
        sb.append(String.format(" Total viajes registrados   : %d%n", historicoViajes.size()));
        sb.append(String.format(" Total recaudado (COP)      : $%,.0f%n", calcularTotalRecaudado()));
        sb.append(String.format(" Tarifa promedio (COP)      : $%,.0f%n", calcularTarifaPromedio()));
        sb.append(String.format(" Promedio calificaciones    : %.2f / 5.0%n", calcularPromedioGeneralCalificaciones()));
        sb.append(String.format(" Flota con SOAT vigente     : %d / %d%n", motoristasSoatOk, motoristasTotales));
        sb.append("--------------------------------------------------\n");
        sb.append(" Top destinos frecuentes:\n");
        ArrayList<String> top = obtenerTopDestinosFrecuentes();
        if (top.isEmpty()) {
            sb.append("  (Sin viajes registrados)\n");
        } else {
            int limite = Math.min(5, top.size());
            for (int i = 0; i < limite; i++) {
                sb.append("  ").append(i + 1).append(". ").append(top.get(i)).append("\n");
            }
        }
        sb.append("==================================================");
        return sb.toString();
    }

    /**
     * Retorna una copia defensiva del histórico de viajes.
     *
     * @return nueva instancia de {@link ArrayList} con los viajes registrados.
     */
    public ArrayList<Viaje> getHistoricoViajes() {
        return new ArrayList<>(this.historicoViajes);
    }
}
