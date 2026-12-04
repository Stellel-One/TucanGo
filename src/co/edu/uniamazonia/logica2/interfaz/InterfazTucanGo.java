package co.edu.uniamazonia.logica2.interfaz;

import co.edu.uniamazonia.logica2.mundo.Administrador;
import co.edu.uniamazonia.logica2.mundo.Calificacion;
import co.edu.uniamazonia.logica2.mundo.EstadoViaje;
import co.edu.uniamazonia.logica2.mundo.Estudiante;
import co.edu.uniamazonia.logica2.mundo.IGenerableTicket;
import co.edu.uniamazonia.logica2.mundo.MetodoPago;
import co.edu.uniamazonia.logica2.mundo.Moto;
import co.edu.uniamazonia.logica2.mundo.Motorista;
import co.edu.uniamazonia.logica2.mundo.Pago;
import co.edu.uniamazonia.logica2.mundo.Persona;
import co.edu.uniamazonia.logica2.mundo.RolAdmin;
import co.edu.uniamazonia.logica2.mundo.ServicioAutenticacion;
import co.edu.uniamazonia.logica2.mundo.ServicioReportes;
import co.edu.uniamazonia.logica2.mundo.Viaje;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Capa de interfaz de consola interactiva de TucanGo (Universidad de la Amazonia).
 *
 * <p>Único punto de entrada del sistema ({@link #main(String[])}). Concentra exclusivamente
 * la lectura por {@link Scanner}, la impresión en consola y el manejo defensivo de excepciones
 * ({@code try-catch}), delegando el 100% de la lógica de negocio al paquete
 * {@code co.edu.uniamazonia.logica2.mundo}.</p>
 */
public class InterfazTucanGo {
    private final Scanner scanner;
    private final ServicioAutenticacion servicioAuth;
    private final ServicioReportes servicioReportes;
    private Persona usuarioActual;

    /**
     * Construye la interfaz de consola e inicializa el sistema con datos representativos precargados.
     */
    public InterfazTucanGo() {
        this.scanner = new Scanner(System.in);
        this.servicioAuth = new ServicioAutenticacion();
        this.servicioReportes = new ServicioReportes();
        this.usuarioActual = null;
        inicializarDatosPrecargados();
    }

    /**
     * Punto de entrada principal de la aplicación TucanGo.
     *
     * @param args argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        InterfazTucanGo app = new InterfazTucanGo();
        app.ejecutar();
    }

    /**
     * Precarga actores, motocicletas y viajes históricos representativos de Florencia, Caquetá,
     * para permitir consultas, filtros, cálculos y reportes inmediatos al iniciar.
     */
    private void inicializarDatosPrecargados() {
        Estudiante est1 = new Estudiante("1006888999", "Camila Rivera", "3124450011",
                "c.rivera@uniamazonia.edu.co", "20241015");
        Estudiante est2 = new Estudiante("1006888111", "Juan Ferrer", "3112239988",
                "j.ferrer@uniamazonia.edu.co", "20241022");
        Estudiante est3 = new Estudiante("1006888222", "Laura Rojas", "3157784411",
                "l.rojas@uniamazonia.edu.co", "20241089");

        Motorista mot1 = new Motorista("1005111222", "Carlos Méndez", "3205551122",
                "c.mendez@tucango.co", true);
        mot1.registrarMoto(new Moto("KLM45G", "Yamaha", "FZ 2.0", 150, true, "SOAT-2026-001", true));
        mot1.registrarMoto(new Moto("XYZ89H", "Honda", "CB 125F", 125, true, "SOAT-2026-002", false));

        Motorista mot2 = new Motorista("1005333444", "Andrés Quintero", "3109987766",
                "a.quintero@tucango.co", true);
        mot2.registrarMoto(new Moto("TUC12A", "Suzuki", "GN 125", 125, true, "SOAT-2026-003", true));

        Motorista mot3 = new Motorista("1005555666", "Diego Vargas", "3143322110",
                "d.vargas@tucango.co", true);
        mot3.registrarMoto(new Moto("VEN99Z", "Bajaj", "Boxer CT100", 100, false, "SOAT-2024-VENC", true));

        Administrador admin = new Administrador("900100200", "Coordinación Bienestar", "3105550000",
                "admin@uniamazonia.edu.co", RolAdmin.BIENESTAR_UNIVERSITARIO);

        servicioAuth.registrarse(est1, "est123");
        servicioAuth.registrarse(est2, "est123");
        servicioAuth.registrarse(est3, "est123");
        servicioAuth.registrarse(mot1, "mot123");
        servicioAuth.registrarse(mot2, "mot123");
        servicioAuth.registrarse(mot3, "mot123");
        servicioAuth.registrarse(admin, "admin123");

        Viaje h1 = crearViajeHistorico("HIST-01", "Sede Porvenir", "Centro IDEMA", 2500,
                MetodoPago.NEQUI, 5.0, "Excelente puntualidad", est1, mot1);
        Viaje h2 = crearViajeHistorico("HIST-02", "Sede Porvenir", "Barrio Juan XXIII", 3500,
                MetodoPago.EFECTIVO, 4.5, "Buen servicio y casco limpio", est2, mot2);
        Viaje h3 = crearViajeHistorico("HIST-03", "Centro IDEMA", "Sede Porvenir", 2500,
                MetodoPago.NEQUI, 5.0, "Rápido y seguro", est3, mot1);
        Viaje h4 = crearViajeHistorico("HIST-04", "Sede Porvenir", "Centro IDEMA", 3000,
                MetodoPago.EFECTIVO, 4.8, "Muy cordial", est1, mot2);

        servicioReportes.registrarViaje(h1);
        servicioReportes.registrarViaje(h2);
        servicioReportes.registrarViaje(h3);
        servicioReportes.registrarViaje(h4);
    }

    private Viaje crearViajeHistorico(String codigo, String origen, String destino, double tarifa,
                                      MetodoPago metodo, double puntaje, String comentario,
                                      Estudiante estudiante, Motorista motorista) {
        Viaje v = new Viaje(codigo, origen, destino, tarifa);
        estudiante.registrarViajeSolicitado(v);
        motorista.aceptarViaje(v);
        v.iniciarViaje();
        v.finalizarViaje();
        Pago p = new Pago(tarifa, metodo);
        p.registrarPagoEstudiante();
        p.confirmarRecepcionMotorista();
        v.setPago(p);
        v.agregarCalificacion(new Calificacion(puntaje, comentario, "ESTUDIANTE"));
        return v;
    }

    /**
     * Inicia el bucle principal de acceso y navegación por menú.
     */
    public void ejecutar() {
        System.out.println("==========================================================");
        System.out.println("      TUCANGO · MOVILIDAD UNIVERSITARIA UNIAMAZONIA       ");
        System.out.println("      Arquitectura POO (.mundo / .interfaz) · Java        ");
        System.out.println("==========================================================");

        boolean ejecutando = true;
        while (ejecutando) {
            if (usuarioActual == null) {
                ejecutando = mostrarMenuAcceso();
            } else {
                mostrarMenuPrincipal();
            }
        }
        System.out.println("\nGracias por utilizar TucanGo. ¡Buen viaje seguro por Florencia!");
    }

    private boolean mostrarMenuAcceso() {
        System.out.println("\n--- CONTROL DE ACCESO (INICIO DE SESIÓN) ---");
        System.out.println("Credenciales precargadas para demostración:");
        System.out.println("  • Estudiante : c.rivera@uniamazonia.edu.co / est123");
        System.out.println("  • Motorista  : c.mendez@tucango.co / mot123");
        System.out.println("  • Admin      : admin@uniamazonia.edu.co / admin123");
        System.out.println("--------------------------------------------");
        System.out.println("1. Iniciar sesión");
        System.out.println("2. Registrar nuevo estudiante");
        System.out.println("0. Salir");

        int opcion = leerEnteroRango("Seleccione una opción", 0, 2);
        switch (opcion) {
            case 1:
                flujoIniciarSesion();
                return true;
            case 2:
                flujoRegistrarEstudiante();
                return true;
            case 0:
            default:
                return false;
        }
    }

    private void flujoIniciarSesion() {
        String correo = leerTextoNoVacio("Correo institucional");
        String clave = leerTextoNoVacio("Contraseña");
        Persona autenticado = servicioAuth.iniciarSesion(correo, clave);
        if (autenticado == null) {
            System.out.println("[ERROR] Credenciales inválidas. Verifique correo y contraseña.");
            return;
        }
        usuarioActual = autenticado;
        System.out.println("\n[OK] Bienvenido(a), " + usuarioActual.getNombre()
                + " | Rol: " + usuarioActual.obtenerRolDescriptivo());
    }

    private void flujoRegistrarEstudiante() {
        try {
            System.out.println("\n--- REGISTRO DE ESTUDIANTE ---");
            String id = leerTextoNoVacio("Cédula / Identificación");
            String nombre = leerTextoNoVacio("Nombre completo");
            String telefono = leerTextoNoVacio("Teléfono");
            String correo = leerTextoNoVacio("Correo institucional (debe contener @)");
            String codigoEst = leerTextoNoVacio("Código estudiantil");
            String clave = leerTextoNoVacio("Contraseña de acceso");

            Estudiante nuevo = new Estudiante(id, nombre, telefono, correo, codigoEst);
            boolean registrado = servicioAuth.registrarse(nuevo, clave);
            if (registrado) {
                System.out.println("[OK] Estudiante registrado sin duplicados. Ya puede iniciar sesión.");
            } else {
                System.out.println("[AVISO] Ya existe un usuario con esa identificación o correo.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[VALIDACIÓN] " + e.getMessage());
        }
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n==========================================================");
        System.out.println(" Sesión activa: " + usuarioActual.getNombre()
                + " (" + usuarioActual.obtenerRolDescriptivo() + ")");
        System.out.println("==========================================================");
        System.out.println("1. Solicitar viaje completo (flujo + pago + ticket digital)");
        System.out.println("2. Consultar, buscar y filtrar viajes históricos");
        System.out.println("3. Eliminar un viaje del histórico por código");
        System.out.println("4. Gestión de flota de motos (registrar / activar / eliminar)");
        System.out.println("5. Demostrar polimorfismo sobre ArrayList<Persona>");
        System.out.println("6. Reporte consolidado y auditoría (solo Administrador)");
        System.out.println("7. Imprimir ticket digital de un viaje existente");
        System.out.println("8. Cerrar sesión / cambiar usuario");

        int opcion = leerEnteroRango("Seleccione una opción", 1, 8);
        switch (opcion) {
            case 1:
                flujoSolicitarViajeCompleto();
                break;
            case 2:
                flujoConsultarYFiltrarViajes();
                break;
            case 3:
                flujoEliminarViaje();
                break;
            case 4:
                flujoGestionFlota();
                break;
            case 5:
                flujoDemostracionPolimorfismo();
                break;
            case 6:
                flujoReporteConsolidadoAdmin();
                break;
            case 7:
                flujoImprimirTicketExistente();
                break;
            case 8:
                servicioAuth.cerrarSesion(usuarioActual.getIdentificacion());
                System.out.println("[OK] Sesión cerrada correctamente.");
                usuarioActual = null;
                break;
            default:
                break;
        }
    }

    private void flujoSolicitarViajeCompleto() {
        if (!(usuarioActual instanceof Estudiante)) {
            System.out.println("[ACCESO DENEGADO] Solo un usuario con rol ESTUDIANTE puede solicitar viajes.");
            return;
        }
        Estudiante estudiante = (Estudiante) usuarioActual;
        ArrayList<Motorista> disponibles = servicioAuth.obtenerMotoristasDisponibles();
        if (disponibles.isEmpty()) {
            System.out.println("[AVISO] No hay motoristas disponibles con SOAT vigente en este momento.");
            return;
        }

        try {
            System.out.println("\n--- NUEVA SOLICITUD DE VIAJE ---");
            String origen = leerTextoNoVacio("Sector de origen (ej. Sede Porvenir)");
            String destino = leerTextoNoVacio("Sector de destino (ej. Centro IDEMA)");
            double tarifa = leerDoublePositivo("Tarifa acordada en COP (ej. 2500)");

            System.out.println("\nMotoristas habilitados (SOAT vigente):");
            for (int i = 0; i < disponibles.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + disponibles.get(i).obtenerResumenPerfil());
            }
            int idxMot = leerEnteroRango("Seleccione motorista", 1, disponibles.size()) - 1;
            Motorista motorista = disponibles.get(idxMot);

            Viaje viaje = estudiante.solicitarViaje(origen, destino, tarifa);
            if (!motorista.aceptarViaje(viaje)) {
                System.out.println("[ERROR] El motorista no pudo aceptar el viaje.");
                return;
            }
            viaje.iniciarViaje();
            estudiante.marcarLlegadaSegura(viaje.getCodigoViaje());

            System.out.println("\nSeleccione método de pago: 1. EFECTIVO | 2. NEQUI");
            int mOp = leerEnteroRango("Método de pago", 1, 2);
            MetodoPago metodo = (mOp == 1) ? MetodoPago.EFECTIVO : MetodoPago.NEQUI;
            Pago pago = new Pago(tarifa, metodo);
            pago.registrarPagoEstudiante();
            pago.confirmarRecepcionMotorista();
            viaje.setPago(pago);

            double puntaje = leerDoubleRango("Califique el servicio (1.0 a 5.0)", 1.0, 5.0);
            String comentario = leerTextoOpcional("Comentario breve (opcional)");
            viaje.agregarCalificacion(new Calificacion(puntaje, comentario, "ESTUDIANTE"));

            servicioReportes.registrarViaje(viaje);

            System.out.println("\n[OK] Viaje finalizado y registrado en histórico.");
            imprimirTicketPolimorfico(viaje);
            imprimirTicketPolimorfico(pago);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR DE VALIDACIÓN] " + e.getMessage());
        }
    }

    /**
     * Demuestra polimorfismo mediante la interfaz {@link IGenerableTicket}.
     *
     * @param generador cualquier objeto del dominio que implemente {@link IGenerableTicket}.
     */
    private void imprimirTicketPolimorfico(IGenerableTicket generador) {
        System.out.println(generador.generarTicketDigital());
    }

    private void flujoConsultarYFiltrarViajes() {
        System.out.println("\n--- CONSULTA Y FILTRADO DE VIAJES ---");
        System.out.println("1. Listar todos los viajes");
        System.out.println("2. Buscar viaje por código exacto");
        System.out.println("3. Filtrar viajes por destino y ver porcentaje de demanda");
        int op = leerEnteroRango("Opción", 1, 3);

        if (op == 1) {
            ArrayList<Viaje> todos = servicioReportes.getHistoricoViajes();
            if (todos.isEmpty()) {
                System.out.println("No hay viajes registrados.");
                return;
            }
            for (Viaje v : todos) {
                System.out.println("  • " + v);
            }
            System.out.printf("Total recaudado: $%,.0f COP | Tarifa promedio: $%,.0f COP%n",
                    servicioReportes.calcularTotalRecaudado(),
                    servicioReportes.calcularTarifaPromedio());
        } else if (op == 2) {
            String codigo = leerTextoNoVacio("Código de viaje (ej. HIST-01)");
            Viaje encontrado = servicioReportes.buscarViajePorCodigo(codigo);
            if (encontrado == null) {
                System.out.println("[AVISO] No existe un viaje con código: " + codigo);
            } else {
                imprimirTicketPolimorfico(encontrado);
            }
        } else {
            String sector = leerTextoNoVacio("Destino o sector a filtrar (ej. Centro)");
            ArrayList<Viaje> filtrados = servicioReportes.consultarViajesPorDestino(sector);
            if (filtrados.isEmpty()) {
                System.out.println("[AVISO] No se encontraron viajes hacia '" + sector + "'.");
            } else {
                for (Viaje v : filtrados) {
                    System.out.println("  • " + v);
                }
                System.out.printf("Demanda del sector '%s': %.1f%%%n",
                        sector, servicioReportes.calcularPorcentajeDemandaSector(sector));
            }
        }
    }

    private void flujoEliminarViaje() {
        System.out.println("\n--- ELIMINAR VIAJE DEL HISTÓRICO ---");
        String codigo = leerTextoNoVacio("Ingrese el código del viaje a eliminar (ej. HIST-04)");
        boolean eliminado = servicioReportes.eliminarViaje(codigo);
        if (eliminado) {
            if (usuarioActual instanceof Estudiante) {
                ((Estudiante) usuarioActual).eliminarViajeSolicitado(codigo);
            }
            System.out.println("[OK] Viaje '" + codigo.toUpperCase() + "' eliminado correctamente.");
        } else {
            System.out.println("[AVISO] No se encontró ningún viaje con el código '" + codigo + "'.");
        }
    }

    private void flujoGestionFlota() {
        if (!(usuarioActual instanceof Motorista)) {
            System.out.println("[ACCESO DENEGADO] Solo un MOTORISTA autenticado puede gestionar su flota.");
            return;
        }
        Motorista mot = (Motorista) usuarioActual;
        System.out.println("\n--- GESTIÓN DE FLOTA (" + mot.getNombre() + ") ---");
        ArrayList<Moto> flota = mot.getMotos();
        if (flota.isEmpty()) {
            System.out.println("No tiene motocicletas registradas.");
        } else {
            for (Moto m : flota) {
                System.out.println("  • " + m);
            }
        }
        System.out.println("1. Registrar nueva motocicleta");
        System.out.println("2. Cambiar motocicleta activa por placa");
        System.out.println("3. Eliminar motocicleta por placa");
        System.out.println("0. Volver");

        int op = leerEnteroRango("Opción", 0, 3);
        try {
            if (op == 1) {
                String placa = leerTextoNoVacio("Placa");
                String marca = leerTextoNoVacio("Marca");
                String modelo = leerTextoNoVacio("Modelo");
                int cc = leerEnteroPositivo("Cilindraje (cc, mayor a 0)");
                boolean soat = leerSiNo("¿Tiene SOAT vigente? (S/N)");
                String numSoat = leerTextoNoVacio("Número de póliza SOAT");
                Moto nueva = new Moto(placa, marca, modelo, cc, soat, numSoat);
                if (mot.registrarMoto(nueva)) {
                    System.out.println("[OK] Motocicleta registrada: " + nueva);
                } else {
                    System.out.println("[AVISO] Ya existe una motocicleta con la placa " + placa.toUpperCase());
                }
            } else if (op == 2) {
                String placa = leerTextoNoVacio("Placa a activar");
                if (mot.seleccionarMotoActiva(placa)) {
                    System.out.println("[OK] Moto activa actualizada: " + mot.obtenerMotoActiva());
                } else {
                    System.out.println("[AVISO] Placa no encontrada en su flota.");
                }
            } else if (op == 3) {
                String placa = leerTextoNoVacio("Placa a eliminar");
                if (mot.eliminarMoto(placa)) {
                    System.out.println("[OK] Motocicleta eliminada de la flota.");
                } else {
                    System.out.println("[AVISO] No existe esa placa en su flota.");
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[VALIDACIÓN] " + e.getMessage());
        }
    }

    private void flujoDemostracionPolimorfismo() {
        System.out.println("\n--- DEMOSTRACIÓN POLIMÓRFICA SOBRE ArrayList<Persona> ---");
        ArrayList<String> perfiles = servicioAuth.listarPerfilesPolimorficos();
        for (String linea : perfiles) {
            System.out.println("  • " + linea);
        }
        System.out.println("Total de instancias en ArrayList<Persona>: " + perfiles.size());
    }

    private void flujoReporteConsolidadoAdmin() {
        if (!(usuarioActual instanceof Administrador)) {
            System.out.println("[ACCESO DENEGADO] Esta sección requiere rol ADMINISTRADOR.");
            return;
        }
        Administrador admin = (Administrador) usuarioActual;
        ArrayList<Persona> usuarios = servicioAuth.getUsuariosRegistrados();
        System.out.println();
        System.out.println(admin.consultarReportesDemanda(servicioReportes, usuarios));
        System.out.println();
        System.out.println(admin.generarResumenAuditoria(usuarios));
    }

    private void flujoImprimirTicketExistente() {
        String codigo = leerTextoNoVacio("Código de viaje para emitir ticket (ej. HIST-01)");
        Viaje viaje = servicioReportes.buscarViajePorCodigo(codigo);
        if (viaje == null) {
            System.out.println("[AVISO] Código de viaje no encontrado.");
            return;
        }
        imprimirTicketPolimorfico(viaje);
        if (viaje.getPago() != null && viaje.getEstado() == EstadoViaje.FINALIZADO) {
            imprimirTicketPolimorfico(viaje.getPago());
        }
    }

    // ==================== LECTORES CON PURGA Y TRY-CATCH ====================

    private int leerEnteroRango(String etiqueta, int min, int max) {
        while (true) {
            System.out.print(etiqueta + " [" + min + "-" + max + "]: ");
            if (!scanner.hasNextLine()) {
                return min;
            }
            String entrada = scanner.nextLine().trim();
            try {
                int valor = Integer.parseInt(entrada);
                if (valor < min || valor > max) {
                    System.out.println("[VALIDACIÓN] Ingrese un número entre " + min + " y " + max + ".");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Entrada inválida ('" + entrada + "'). Debe ingresar un número entero.");
            }
        }
    }

    private int leerEnteroPositivo(String etiqueta) {
        while (true) {
            System.out.print(etiqueta + ": ");
            if (!scanner.hasNextLine()) {
                return 1;
            }
            String entrada = scanner.nextLine().trim();
            try {
                int valor = Integer.parseInt(entrada);
                if (valor <= 0) {
                    System.out.println("[VALIDACIÓN] El valor debe ser un entero positivo mayor a cero.");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Entrada inválida ('" + entrada + "'). Ingrese un número entero.");
            }
        }
    }

    private double leerDoublePositivo(String etiqueta) {
        while (true) {
            System.out.print(etiqueta + ": ");
            if (!scanner.hasNextLine()) {
                return 0.0;
            }
            String entrada = scanner.nextLine().trim().replace(",", ".");
            try {
                double valor = Double.parseDouble(entrada);
                if (Double.isNaN(valor) || Double.isInfinite(valor) || valor <= 0) {
                    System.out.println("[VALIDACIÓN] Ingrese un valor numérico positivo válido.");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Entrada inválida ('" + entrada + "'). Debe ingresar un número.");
            }
        }
    }

    private double leerDoubleRango(String etiqueta, double min, double max) {
        while (true) {
            System.out.print(etiqueta + ": ");
            if (!scanner.hasNextLine()) {
                return max;
            }
            String entrada = scanner.nextLine().trim().replace(",", ".");
            try {
                double valor = Double.parseDouble(entrada);
                if (Double.isNaN(valor) || Double.isInfinite(valor) || valor < min || valor > max) {
                    System.out.println("[VALIDACIÓN] El valor debe estar entre " + min + " y " + max + ".");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Entrada inválida ('" + entrada + "'). Ingrese un número decimal.");
            }
        }
    }

    private String leerTextoNoVacio(String etiqueta) {
        while (true) {
            System.out.print(etiqueta + ": ");
            if (!scanner.hasNextLine()) {
                return "";
            }
            String entrada = scanner.nextLine().trim();
            if (!entrada.isEmpty()) {
                return entrada;
            }
            System.out.println("[VALIDACIÓN] Este campo es obligatorio y no puede quedar vacío.");
        }
    }

    private String leerTextoOpcional(String etiqueta) {
        System.out.print(etiqueta + ": ");
        if (!scanner.hasNextLine()) {
            return "";
        }
        return scanner.nextLine().trim();
    }

    private boolean leerSiNo(String etiqueta) {
        while (true) {
            System.out.print(etiqueta + ": ");
            if (!scanner.hasNextLine()) {
                return false;
            }
            String entrada = scanner.nextLine().trim().toUpperCase();
            if (entrada.equals("S") || entrada.equals("SI") || entrada.equals("SÍ")) {
                return true;
            }
            if (entrada.equals("N") || entrada.equals("NO")) {
                return false;
            }
            System.out.println("[VALIDACIÓN] Responda 'S' para Sí o 'N' para No.");
        }
    }
}
