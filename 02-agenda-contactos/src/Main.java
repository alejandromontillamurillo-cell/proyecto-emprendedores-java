import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Agenda de contactos en consola. Los datos viven sólo durante esta ejecución. */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final List<Contacto> CONTACTOS = new ArrayList<>();

    public static void main(String[] args) {
        boolean continuar = true;
        System.out.println("=== AGENDA DE CONTACTOS ===");

        while (continuar) {
            mostrarMenu();
            String opcion = SCANNER.nextLine().trim();
            switch (opcion) {
                case "1":
                    agregarContacto();
                    break;
                case "2":
                    listarContactos();
                    break;
                case "3":
                    buscarContacto();
                    break;
                case "4":
                    eliminarContacto();
                    break;
                case "0":
                    continuar = false;
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida. Elige una opción del menú.");
            }
        }
        SCANNER.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("1. Añadir contacto");
        System.out.println("2. Ver todos los contactos");
        System.out.println("3. Buscar por nombre");
        System.out.println("4. Eliminar contacto");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void agregarContacto() {
        System.out.print("Nombre: ");
        String nombre = SCANNER.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        System.out.print("Teléfono: ");
        String telefono = SCANNER.nextLine().trim();
        if (telefono.isEmpty()) {
            System.out.println("El teléfono no puede estar vacío.");
            return;
        }

        System.out.print("Correo electrónico: ");
        String correo = SCANNER.nextLine().trim();
        if (correo.isEmpty()) {
            System.out.println("El correo no puede estar vacío.");
            return;
        }

        CONTACTOS.add(new Contacto(nombre, telefono, correo));
        System.out.println("Contacto añadido correctamente.");
    }

    private static void listarContactos() {
        if (CONTACTOS.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }

        System.out.println("\n--- Contactos ---");
        for (int i = 0; i < CONTACTOS.size(); i++) {
            System.out.println((i + 1) + ". " + CONTACTOS.get(i));
        }
    }

    private static void buscarContacto() {
        if (CONTACTOS.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }

        System.out.print("Escribe el nombre o parte del nombre: ");
        String consulta = SCANNER.nextLine().trim().toLowerCase();
        if (consulta.isEmpty()) {
            System.out.println("La búsqueda no puede estar vacía.");
            return;
        }

        int encontrados = 0;
        for (Contacto contacto : CONTACTOS) {
            if (contacto.getNombre().toLowerCase().contains(consulta)) {
                System.out.println(contacto);
                encontrados++;
            }
        }
        if (encontrados == 0) {
            System.out.println("No se encontraron contactos con ese nombre.");
        }
    }

    private static void eliminarContacto() {
        if (CONTACTOS.isEmpty()) {
            System.out.println("No hay contactos que eliminar.");
            return;
        }

        listarContactos();
        System.out.print("Número del contacto que quieres eliminar (0 para cancelar): ");
        String textoNumero = SCANNER.nextLine().trim();
        int numero;
        try {
            numero = Integer.parseInt(textoNumero);
        } catch (NumberFormatException e) {
            System.out.println("Escribe un número de la lista.");
            return;
        }

        if (numero == 0) {
            System.out.println("Eliminación cancelada.");
            return;
        }
        if (numero < 1 || numero > CONTACTOS.size()) {
            System.out.println("Ese número no corresponde a ningún contacto.");
            return;
        }

        Contacto eliminado = CONTACTOS.remove(numero - 1);
        System.out.println("Contacto eliminado: " + eliminado.getNombre());
    }
}
