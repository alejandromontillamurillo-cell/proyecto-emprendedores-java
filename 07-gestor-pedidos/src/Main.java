import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Gestor de pedidos para practicar enums, objetos y reglas de negocio. */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final List<Pedido> PEDIDOS = new ArrayList<>();
    private static int siguienteId = 1;

    public static void main(String[] args) {
        boolean continuar = true;
        System.out.println("=== GESTOR DE PEDIDOS ===");

        while (continuar) {
            mostrarMenu();
            String opcion = SCANNER.nextLine().trim();
            switch (opcion) {
                case "1":
                    crearPedido();
                    break;
                case "2":
                    listarPedidos();
                    break;
                case "3":
                    cambiarEstado();
                    break;
                case "4":
                    mostrarResumen();
                    break;
                case "0":
                    continuar = false;
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        SCANNER.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("1. Crear pedido");
        System.out.println("2. Ver todos los pedidos");
        System.out.println("3. Cambiar estado de un pedido");
        System.out.println("4. Ver resumen de pedidos activos");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void crearPedido() {
        System.out.print("Nombre del cliente: ");
        String cliente = SCANNER.nextLine().trim();
        if (cliente.isEmpty()) {
            System.out.println("El nombre del cliente no puede estar vacío.");
            return;
        }

        System.out.print("Descripción del pedido: ");
        String descripcion = SCANNER.nextLine().trim();
        if (descripcion.isEmpty()) {
            System.out.println("La descripción no puede estar vacía.");
            return;
        }

        System.out.print("Importe del pedido: ");
        BigDecimal importe = leerImportePositivo();
        if (importe == null) {
            return;
        }

        Pedido pedido = new Pedido(siguienteId, cliente, descripcion, importe);
        PEDIDOS.add(pedido);
        siguienteId++;
        System.out.println("Pedido creado: " + pedido);
    }

    private static BigDecimal leerImportePositivo() {
        String texto = SCANNER.nextLine().trim().replace(',', '.');
        try {
            BigDecimal importe = new BigDecimal(texto);
            if (importe.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("El importe debe ser mayor que cero.");
                return null;
            }
            return importe;
        } catch (NumberFormatException e) {
            System.out.println("Importe no válido. Ejemplo: 24,90.");
            return null;
        }
    }

    private static void listarPedidos() {
        if (PEDIDOS.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }
        System.out.println("\n--- Pedidos ---");
        for (Pedido pedido : PEDIDOS) {
            System.out.println(pedido);
        }
    }

    private static void cambiarEstado() {
        if (PEDIDOS.isEmpty()) {
            System.out.println("No hay pedidos que actualizar.");
            return;
        }
        listarPedidos();
        System.out.print("ID del pedido (0 para cancelar): ");
        Integer id = leerEnteroNoNegativo();
        if (id == null) {
            return;
        }
        if (id == 0) {
            System.out.println("Cambio cancelado.");
            return;
        }

        Pedido pedido = buscarPedido(id);
        if (pedido == null) {
            System.out.println("No existe un pedido con ese ID.");
            return;
        }

        System.out.println("Estado actual: " + pedido.getEstado());
        System.out.println("Estados disponibles: " + pedido.getEstado().estadosSiguientes());
        System.out.print("Nuevo estado (escribe uno de la lista): ");
        String textoEstado = SCANNER.nextLine().trim().toUpperCase();
        EstadoPedido nuevoEstado;
        try {
            nuevoEstado = EstadoPedido.valueOf(textoEstado);
        } catch (IllegalArgumentException e) {
            System.out.println("Ese estado no existe.");
            return;
        }

        try {
            pedido.cambiarEstado(nuevoEstado);
            System.out.println("Estado actualizado: " + pedido);
        } catch (IllegalStateException e) {
            System.out.println("No se pudo cambiar el estado: " + e.getMessage());
        }
    }

    private static Pedido buscarPedido(int id) {
        for (Pedido pedido : PEDIDOS) {
            if (pedido.getId() == id) {
                return pedido;
            }
        }
        return null;
    }

    private static Integer leerEnteroNoNegativo() {
        String texto = SCANNER.nextLine().trim();
        try {
            int valor = Integer.parseInt(texto);
            if (valor < 0) {
                System.out.println("El número no puede ser negativo.");
                return null;
            }
            return valor;
        } catch (NumberFormatException e) {
            System.out.println("Escribe un número entero válido.");
            return null;
        }
    }

    private static void mostrarResumen() {
        BigDecimal totalActivo = BigDecimal.ZERO;
        int cantidadActiva = 0;
        int cantidadEntregada = 0;
        int cantidadCancelada = 0;

        for (Pedido pedido : PEDIDOS) {
            if (pedido.getEstado() == EstadoPedido.ENTREGADO) {
                cantidadEntregada++;
            } else if (pedido.getEstado() == EstadoPedido.CANCELADO) {
                cantidadCancelada++;
            } else {
                cantidadActiva++;
                totalActivo = totalActivo.add(pedido.getImporte());
            }
        }

        System.out.println("\n--- Resumen ---");
        System.out.println("Pedidos activos: " + cantidadActiva);
        System.out.println("Importe de pedidos activos: " + totalActivo.toPlainString());
        System.out.println("Entregados: " + cantidadEntregada);
        System.out.println("Cancelados: " + cantidadCancelada);
    }
}
