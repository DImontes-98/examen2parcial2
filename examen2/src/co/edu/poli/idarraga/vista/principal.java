package co.edu.poli.idarraga.vista;

import java.io.*;
import java.util.Scanner;
import co.edu.poli.idarraga.model.*;

public class principal {

    // Arreglos con memoria fija
    static Pintura[] pinturas = new Pintura[10];
    static Escultura[] esculturas = new Escultura[10];
    static int totalPinturas = 0;
    static int totalEsculturas = 0;

    // Artistas predefinidos 
    static Artista[] artistas = {
        new Artista(1, "Danielof", "Italiana"),
        new Artista(2, "Alberto Angel", "ingles"),
        new Artista(3, "Salvador Montes", "Española")
    };

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n---- MENU DE OPCIONES ----");
            System.out.println("1. Crear pintura");
            System.out.println("2. Crear escultura");
            System.out.println("3. Listar todas las obras");
            System.out.println("4. Consultar una obra especifica");
            System.out.println("5. Modificar obra");
            System.out.println("6. Eliminar obra");
            System.out.println("7. Guardar en archivo (serializar)");
            System.out.println("8. Leer archivo (deserializar)");
            System.out.println("9. Salir");
            System.out.print("Elija una opcion : ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("=== CREAR PINTURA ===");
                    if (totalPinturas >= pinturas.length) {
                        System.out.println("No hay espacio disponible.");
                        break;
                    }
                    System.out.print("Codigo: ");
                    String codP = scanner.nextLine();
                    System.out.print("Titulo: ");
                    String titP = scanner.nextLine();
                    System.out.print("Fecha de creacion (anio): ");
                    String fechaP = scanner.nextLine();
                    System.out.print("Dimensiones: ");
                    String dimP = scanner.nextLine();
                    System.out.println("Seleccione artista:");
                    for (int i = 0; i < artistas.length; i++) {
                        System.out.println("  " + artistas[i].getId() + ". " + artistas[i].getNombre());
                    }
                    System.out.print("Opcion: ");
                    int idArtP = Integer.parseInt(scanner.nextLine()) - 1;
                    System.out.print("Tecnica (oleo, acuarela, etc): ");
                    String tec = scanner.nextLine();

                    pinturas[totalPinturas] = new Pintura(codP, titP, fechaP, dimP, artistas[idArtP], tec);
                    totalPinturas++;
                    System.out.println("Pintura creada correctamente.");
                    break;

                case 2:
                    System.out.println("=== CREAR ESCULTURA ===");
                    if (totalEsculturas >= esculturas.length) {
                        System.out.println("No hay espacio disponible.");
                        break;
                    }
                    System.out.print("Codigo: ");
                    String codE = scanner.nextLine();
                    System.out.print("Titulo: ");
                    String titE = scanner.nextLine();
                    System.out.print("Fecha de creacion (anio): ");
                    String fechaE = scanner.nextLine();
                    System.out.print("Dimensiones: ");
                    String dimE = scanner.nextLine();
                    System.out.println("Seleccione artista:");
                    for (int i = 0; i < artistas.length; i++) {
                        System.out.println("  " + artistas[i].getId() + ". " + artistas[i].getNombre());
                    }
                    System.out.print("Opcion: ");
                    int idArtE = Integer.parseInt(scanner.nextLine()) - 1;
                    System.out.print("Material (marmol, bronce, etc): ");
                    String mat = scanner.nextLine();

                    esculturas[totalEsculturas] = new Escultura(codE, titE, fechaE, dimE, artistas[idArtE], mat);
                    totalEsculturas++;
                    System.out.println("Escultura creada correctamente.");
                    break;

                case 3:
                    System.out.println("=== LISTAR TODAS LAS OBRAS ===");
                    if (totalPinturas == 0 && totalEsculturas == 0) {
                        System.out.println("No hay obras registradas.");
                        break;
                    }
                    System.out.println("-- PINTURAS --");
                    for (int i = 0; i < totalPinturas; i++) {
                        System.out.println((i + 1) + ". " + pinturas[i].generarResumen());
                    }
                    System.out.println("-- ESCULTURAS --");
                    for (int i = 0; i < totalEsculturas; i++) {
                        System.out.println((i + 1) + ". " + esculturas[i].generarResumen());
                    }
                    break;

                case 4:
                    System.out.println("=== CONSULTAR OBRA ESPECIFICA ===");
                    System.out.print("Ingrese el codigo de la obra: ");
                    String codBuscar = scanner.nextLine();
                    boolean encontrada = false;
                    for (int i = 0; i < totalPinturas; i++) {
                        if (pinturas[i].getCodigo().equalsIgnoreCase(codBuscar)) {
                            System.out.println(pinturas[i].generarResumen());
                            encontrada = true;
                            break;
                        }
                    }
                    if (!encontrada) {
                        for (int i = 0; i < totalEsculturas; i++) {
                            if (esculturas[i].getCodigo().equalsIgnoreCase(codBuscar)) {
                                System.out.println(esculturas[i].generarResumen());
                                encontrada = true;
                                break;
                            }
                        }
                    }
                    if (!encontrada) System.out.println("Obra no encontrada.");
                    break;

                case 5:
                    System.out.println("--- MODIFICAR OBRA ---");
                    System.out.print("Ingrese el codigo de la obra a modificar: ");
                    String codMod = scanner.nextLine();
                    boolean modificada = false;
                    for (int i = 0; i < totalPinturas; i++) {
                        if (pinturas[i].getCodigo().equalsIgnoreCase(codMod)) {
                            System.out.print("Nuevo titulo: ");
                            pinturas[i].setTitulo(scanner.nextLine());
                            System.out.print("Nueva fecha de creacion (anio): ");
                            pinturas[i].setFechaCreacion(scanner.nextLine());
                            System.out.print("Nuevas dimensiones: ");
                            pinturas[i].setDimensiones(scanner.nextLine());
                            System.out.println("Artistas disponibles:");
                            for (int j = 0; j < artistas.length; j++) {
                                System.out.println("  " + artistas[j].getId() + ". " + artistas[j].getNombre());
                            }
                            System.out.print("Seleccione artista: ");
                            int idArtMod = Integer.parseInt(scanner.nextLine()) - 1;
                            pinturas[i].setArtista(artistas[idArtMod]);
                            System.out.print("Nueva tecnica: ");
                            pinturas[i].setTecnica(scanner.nextLine());
                            System.out.println("Pintura modificada correctamente.");
                            modificada = true;
                            break;
                        }
                    }
                    if (!modificada) {
                        for (int i = 0; i < totalEsculturas; i++) {
                            if (esculturas[i].getCodigo().equalsIgnoreCase(codMod)) {
                                System.out.print("Nuevo titulo: ");
                                esculturas[i].setTitulo(scanner.nextLine());
                                System.out.print("Nueva fecha de creacion (anio): ");
                                esculturas[i].setFechaCreacion(scanner.nextLine());
                                System.out.print("Nuevas dimensiones: ");
                                esculturas[i].setDimensiones(scanner.nextLine());
                                System.out.println("Artistas disponibles:");
                                for (int j = 0; j < artistas.length; j++) {
                                    System.out.println("  " + artistas[j].getId() + ". " + artistas[j].getNombre());
                                }
                                System.out.print("Seleccione artista: ");
                                int idArtModE = Integer.parseInt(scanner.nextLine()) - 1;
                                esculturas[i].setArtista(artistas[idArtModE]);
                                System.out.print("Nuevo material: ");
                                esculturas[i].setMaterial(scanner.nextLine());
                                System.out.println("Escultura modificada correctamente.");
                                modificada = true;
                                break;
                            }
                        }
                    }
                    if (!modificada) System.out.println("Obra no encontrada.");
                    break;

                case 6:
                    System.out.println("--- ELIMINAR OBRA ---");
                    System.out.print("Ingrese el codigo de la obra a eliminar: ");
                    String codElim = scanner.nextLine();
                    boolean eliminada = false;
                    for (int i = 0; i < totalPinturas; i++) {
                        if (pinturas[i].getCodigo().equalsIgnoreCase(codElim)) {
                            for (int j = i; j < totalPinturas - 1; j++) {
                                pinturas[j] = pinturas[j + 1];
                            }
                            pinturas[totalPinturas - 1] = null;
                            totalPinturas--;
                            System.out.println("Pintura eliminada correctamente.");
                            eliminada = true;
                            break;
                        }
                    }
                    if (!eliminada) {
                        for (int i = 0; i < totalEsculturas; i++) {
                            if (esculturas[i].getCodigo().equalsIgnoreCase(codElim)) {
                                for (int j = i; j < totalEsculturas - 1; j++) {
                                    esculturas[j] = esculturas[j + 1];
                                }
                                esculturas[totalEsculturas - 1] = null;
                                totalEsculturas--;
                                System.out.println("Escultura eliminada correctamente.");
                                eliminada = true;
                                break;
                            }
                        }
                    }
                    if (!eliminada) System.out.println("Obra no encontrada.");
                    break;

                case 7:
                    System.out.println("--- SERIALIZAR ---");
                    try {
                        ObjectOutputStream oos = new ObjectOutputStream(
                            new FileOutputStream("obras.bin"));
                        oos.writeObject(pinturas);
                        oos.writeInt(totalPinturas);
                        oos.writeObject(esculturas);
                        oos.writeInt(totalEsculturas);
                        oos.close();
                        System.out.println("Obras guardadas correctamente en obras.bin");
                    } catch (IOException e) {
                        System.out.println("Error al serializar: " + e.getMessage());
                    }
                    break;

                case 8:
                    System.out.println("--- DESERIALIZAR ---");
                    try {
                        ObjectInputStream ois = new ObjectInputStream(
                            new FileInputStream("obras.bin"));
                        pinturas = (Pintura[]) ois.readObject();
                        totalPinturas = ois.readInt();
                        esculturas = (Escultura[]) ois.readObject();
                        totalEsculturas = ois.readInt();
                        ois.close();
                        System.out.println("Obras cargadas correctamente.");
                    } catch (IOException | ClassNotFoundException e) {
                        System.out.println("Error al deserializar: " + e.getMessage());
                    }
                    break;

                case 9:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 9);

        scanner.close();
    }
}