import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Publicacion> publicaciones = new ArrayList<>();
        int opcionPrincipal;

        do {
            System.out.println("\n=== REGISTRO DE PUBLICACIONES ===");
            System.out.println("1. Registrar Libro");
            System.out.println("2. Registrar Disco");
            System.out.println("3. Registrar Video");
            System.out.println("4. Ver publicaciones guardadas");
            System.out.println("5. Eliminar una publicacion");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");
            opcionPrincipal = Integer.parseInt(scanner.nextLine());

            switch (opcionPrincipal) {
                case 1:
                    System.out.println("\n-- Ingrese los datos del Libro --");
                    System.out.print("Título: ");
                    String tituloLibro = scanner.nextLine();
                    System.out.print("Precio: ");
                    double precioLibro = Double.parseDouble(scanner.nextLine());
                    System.out.print("Número de páginas: ");
                    int paginasLibro = Integer.parseInt(scanner.nextLine());
                    System.out.print("Año de publicación: ");
                    int anioLibro = Integer.parseInt(scanner.nextLine());
                    publicaciones.add(new Libro(paginasLibro, anioLibro, tituloLibro, precioLibro));
                    System.out.println("Libro registrado exitosamente.");
                    break;
                case 2:
                    System.out.println("\n-- Ingrese los datos del Disco --");
                    System.out.print("Título: ");
                    String tituloDisco = scanner.nextLine();
                    System.out.print("Precio: ");
                    double precioDisco = Double.parseDouble(scanner.nextLine());
                    System.out.print("Duración en minutos (ej. 45.5): ");
                    float duracionDisco = Float.parseFloat(scanner.nextLine());
                    publicaciones.add(new Disco(duracionDisco, tituloDisco, precioDisco));
                    System.out.println("Disco registrado exitosamente.");
                    break;
                case 3:
                    System.out.println("\n-- Ingrese los datos del Video --");
                    System.out.print("Título: ");
                    String tituloVideo = scanner.nextLine();
                    System.out.print("Precio: ");
                    double precioVideo = Double.parseDouble(scanner.nextLine());
                    System.out.print("Duración en horas (ej. 1.5): ");
                    float duracionVideo = Float.parseFloat(scanner.nextLine());
                    
                    System.out.print("Seleccione el idioma (1: ESPAÑOL, 2: INGLES, 3: PORTUGUES): ");
                    int opcionIdioma = Integer.parseInt(scanner.nextLine());
                    Idioma idiomaSeleccionado = Idioma.ESPANOL;
                    if (opcionIdioma == 2) idiomaSeleccionado = Idioma.INGLES;
                    else if (opcionIdioma == 3) idiomaSeleccionado = Idioma.PORTUGUES;
                    
                    publicaciones.add(new Video(idiomaSeleccionado, duracionVideo, tituloVideo, precioVideo));
                    System.out.println("Video registrado exitosamente.");
                    break;
                case 4:
                    System.out.println("\n==================================");
                    System.out.println("       DATOS REGISTRADOS");
                    System.out.println("==================================");
                    if (publicaciones.isEmpty()) {
                        System.out.println("No hay publicaciones registradas.");
                    } else {
                        for (int i = 0; i < publicaciones.size(); i++) {
                            System.out.println((i + 1) + ". " + publicaciones.get(i).toString());
                        }
                    }
                    break;
                case 5:
                    if (publicaciones.isEmpty()) {
                        System.out.println("No hay publicaciones para eliminar.");
                    } else {
                        System.out.println("\n==================================");
                        System.out.println("       ELIMINAR PUBLICACION");
                        System.out.println("==================================");
                        for (int i = 0; i < publicaciones.size(); i++) {
                            System.out.println((i + 1) + ". " + publicaciones.get(i).toString());
                        }
                        System.out.print("Ingrese el numero de la publicacion a eliminar: ");
                        int index = Integer.parseInt(scanner.nextLine()) - 1;
                        if (index >= 0 && index < publicaciones.size()) {
                            publicaciones.remove(index);
                            System.out.println("Publicacion eliminada exitosamente.");
                        } else {
                            System.out.println("Índice no válido.");
                        }
                    }
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcionPrincipal != 6);

        scanner.close();
    }
}