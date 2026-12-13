import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Aplicación de consola para administrar una agenda persistente de proveedores. */
public class Main {
    public static void main(String[] args) {
        try {
            ejecutar();
        } catch (IOException e) {
            System.out.println("No se pudo acceder al archivo de proveedores: " + e.getMessage());
        }
    }

    private static void ejecutar() throws IOException {
        ProveedorRepositorio repositorio = new ProveedorRepositorio(Paths.get("datos", "proveedores.txt"));
        List<Proveedor> proveedores = repositorio.cargar();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            System.out.println("=== AGENDA DE PROVEEDORES ===");
            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();
                switch (opcion) {
                    case "1":
                        agregarProveedor(scanner, proveedores, repositorio);
                        break;
                    case "2":
                        listar(proveedores);
                        break;
                    case "3":
                        buscar(scanner, proveedores);
                        break;
                    case "4":
                        eliminar(scanner, proveedores, repositorio);
                        break;
                    case "0":
                        continuar = false;
                        System.out.println("Los cambios están guardados. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n1. Añadir proveedor");
        System.out.println("2. Listar proveedores");
        System.out.println("3. Buscar proveedor");
        System.out.println("4. Eliminar proveedor por correo");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void agregarProveedor(Scanner scanner, List<Proveedor> proveedores,
                                        ProveedorRepositorio repositorio) throws IOException {
        try {
            System.out.print("Nombre de empresa o persona: ");
            String nombre = scanner.nextLine();
            System.out.print("Categoría o servicio: ");
            String categoria = scanner.nextLine();
            System.out.print("Correo electrónico: ");
            String correo = scanner.nextLine().trim();

            boolean repetido = proveedores.stream()
                    .anyMatch(p -> p.getCorreo().equalsIgnoreCase(correo));
            if (repetido) {
                System.out.println("Ya existe un proveedor con ese correo.");
                return;
            }
            proveedores.add(new Proveedor(nombre, categoria, correo));
            repositorio.guardar(proveedores);
            System.out.println("Proveedor guardado.");
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo añadir: " + e.getMessage());
        }
    }

    private static void listar(List<Proveedor> proveedores) {
        if (proveedores.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }
        System.out.println("\n--- Proveedores ---");
        for (int i = 0; i < proveedores.size(); i++) {
            System.out.println((i + 1) + ". " + proveedores.get(i));
        }
    }

    private static void buscar(Scanner scanner, List<Proveedor> proveedores) {
        System.out.print("Texto a buscar (nombre, categoría o correo): ");
        String consulta = scanner.nextLine().trim().toLowerCase();
        if (consulta.isEmpty()) {
            System.out.println("Escribe un texto para buscar.");
            return;
        }
        List<Proveedor> encontrados = new ArrayList<>();
        for (Proveedor proveedor : proveedores) {
            if (proveedor.getNombre().toLowerCase().contains(consulta)
                    || proveedor.getCategoria().toLowerCase().contains(consulta)
                    || proveedor.getCorreo().toLowerCase().contains(consulta)) {
                encontrados.add(proveedor);
            }
        }
        listar(encontrados);
    }

    private static void eliminar(Scanner scanner, List<Proveedor> proveedores,
                                 ProveedorRepositorio repositorio) throws IOException {
        System.out.print("Correo exacto del proveedor que quieres eliminar: ");
        String correo = scanner.nextLine().trim();
        boolean eliminado = proveedores.removeIf(p -> p.getCorreo().equalsIgnoreCase(correo));
        if (eliminado) {
            repositorio.guardar(proveedores);
            System.out.println("Proveedor eliminado.");
        } else {
            System.out.println("No se encontró ese correo.");
        }
    }
}
