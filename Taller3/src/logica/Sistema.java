package logica;
import java.util.ArrayList;
import java.util.Scanner;

import objeto.Hechizo;
import objeto.Mago;

public class Sistema {

    private ArrayList<Mago> magos;
    private ArrayList<Hechizo> hechizos;
    private ArchivoManager archivoManager;

    private Scanner scanner;

    public Sistema() {
        magos = new ArrayList<>();
        hechizos = new ArrayList<>();
        scanner = new Scanner(System.in);
        archivoManager = new ArchivoManager();

        hechizos =
            archivoManager.cargarHechizos("Hechizos.txt");

        magos =
            archivoManager.cargarMagos(
                "Magos.txt",
                hechizos
            );
        System.out.println("Hechizos cargados: "
                + hechizos.size());

        System.out.println("Magos cargados: "
                + magos.size());
    }

    public void iniciarMenu() {

        int opcion;

        do {
            System.out.println("=== MENU PRINCIPAL ===");
            System.out.println("1. Administrador");
            System.out.println("2. Analista");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");

            opcion = scanner.nextInt();

            switch(opcion) {
                case 1:
                    menuAdministrador();
                    break;

                case 2:
                    menuAnalista();
                    break;

                case 3:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while(opcion != 3);
    }

    public void menuAdministrador() {

        int opcion;

        do {

            System.out.println("\n=== ADMINISTRADOR ===");
            System.out.println("1. Agregar Mago");
            System.out.println("2. Modificar Mago");
            System.out.println("3. Eliminar Mago");
            System.out.println("4. Agregar Hechizo");
            System.out.println("5. Modificar Hechizo");
            System.out.println("6. Eliminar Hechizo");
            System.out.println("7. Volver");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch(opcion) {

                case 1:
                    agregarMago();
                    break;

                case 2:
                    modificarMago();
                    break;

                case 3:
                    eliminarMago();
                    break;

                case 4:
                    agregarHechizo();
                    break;

                case 5:
                    modificarHechizo();
                    break;

                case 6:
                    eliminarHechizo();
                    break;
            }

        } while(opcion != 7);
    }
    public void agregarMago() {

        System.out.print("Nombre del mago: ");
        String nombre = scanner.nextLine();

        Mago nuevo = new Mago(nombre);

        magos.add(nuevo);

        archivoManager.guardarMagos(magos);

        System.out.println("Mago agregado.");
    }
    public void modificarMago() {

        System.out.print("Nombre del mago: ");
        String nombre = scanner.nextLine();

        for(Mago m : magos) {

            if(m.getNombre().equalsIgnoreCase(nombre)) {

                System.out.print("Nuevo nombre: ");
                String nuevo = scanner.nextLine();

                m.setNombre(nuevo);

                archivoManager.guardarMagos(magos);

                System.out.println("Modificado.");
                return;
            }
        }

        System.out.println("No encontrado.");
    }
    public void eliminarMago() {

        System.out.print("Nombre del mago: ");
        String nombre = scanner.nextLine();

        for(int i = 0; i < magos.size(); i++) {

            if(magos.get(i)
                    .getNombre()
                    .equalsIgnoreCase(nombre)) {

                magos.remove(i);

                archivoManager.guardarMagos(magos);

                System.out.println("Eliminado.");
                return;
            }
        }

        System.out.println("No encontrado.");
    }
    public void agregarHechizo() {

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Tipo: ");
        String tipo = scanner.nextLine();

        System.out.print("Daño: ");
        int danio = scanner.nextInt();

        Hechizo nuevo = null;
    
    }
    public void modificarHechizo() {

        System.out.print(
            "Nombre del hechizo: ");

        String nombre =
            scanner.nextLine();

        Hechizo encontrado = null;

        for(Hechizo h : hechizos) {

            if(h.getNombre()
                .equalsIgnoreCase(nombre)) {

                encontrado = h;
                break;
            }
        }

        if(encontrado == null) {

            System.out.println(
                "No encontrado");

            return;
        }

        hechizos.remove(encontrado);

        agregarHechizo();

        archivoManager.guardarHechizos(
            hechizos);
    }
    public void eliminarHechizo() {

        System.out.print(
            "Nombre del hechizo: ");

        String nombre =
            scanner.nextLine();

        for(int i = 0;
            i < hechizos.size();
            i++) {

            if(hechizos.get(i)
                .getNombre()
                .equalsIgnoreCase(nombre)) {

                hechizos.remove(i);

                archivoManager
                    .guardarHechizos(
                        hechizos);

                System.out.println(
                    "Eliminado");

                return;
            }
        }

        System.out.println(
            "No encontrado");
    }
    public void menuAnalista() {

        int opcion;

        do {

            System.out.println("\n=== ANALISTA ===");
            System.out.println("1. Top 10 Mejores Hechizos");
            System.out.println("2. Top 3 Mejores Magos");
            System.out.println("3. Mostrar todos los Hechizos");
            System.out.println("4. Mostrar todos los Magos");
            System.out.println("5. Mostrar Hechizos con Puntaje");
            System.out.println("6. Mostrar Magos con Puntaje");
            System.out.println("7. Volver");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch(opcion) {

                case 1:
                    top10Hechizos();
                    break;

                case 2:
                    top3Magos();
                    break;

                case 3:
                    mostrarHechizos();
                    break;

                case 4:
                    mostrarMagos();
                    break;

                case 5:
                    mostrarHechizosConPuntaje();
                    break;

                case 6:
                    mostrarMagosConPuntaje();
                    break;

                case 7:
                    System.out.println("Volviendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while(opcion != 7);
    }
    public void mostrarHechizos() {

        for(Hechizo h : hechizos) {

            System.out.println(
                    h.getNombre()
            );
        }
    }
    public void mostrarMagos() {

        for(Mago m : magos) {

            System.out.println(
                    m.getNombre()
            );
        }
    }
    public void mostrarHechizosConPuntaje() {

        for(Hechizo h : hechizos) {

            System.out.println(
                    h.getNombre()
                    + " -> "
                    + h.calcularPuntaje()
            );
        }
    }
    public void mostrarMagosConPuntaje() {

        for(Mago m : magos) {

            System.out.println(
                    m.getNombre()
                    + " -> "
                    + m.calcularPuntaje()
            );
        }
    }
    public void top10Hechizos() {

        ArrayList<Hechizo> copia =
                new ArrayList<>(hechizos);

        copia.sort(
                (h1, h2) ->
                        Double.compare(
                                h2.calcularPuntaje(),
                                h1.calcularPuntaje()
                        )
        );

        int limite =
                Math.min(10, copia.size());

        for(int i = 0; i < limite; i++) {

            Hechizo h = copia.get(i);

            System.out.println(
                    (i + 1)
                    + ". "
                    + h.getNombre()
                    + " -> "
                    + h.calcularPuntaje()
            );
        }
    }
    public void top3Magos() {

        ArrayList<Mago> copia =
                new ArrayList<>(magos);

        copia.sort(
                (m1, m2) ->
                        Double.compare(
                                m2.calcularPuntaje(),
                                m1.calcularPuntaje()
                        )
        );

        int limite =
                Math.min(3, copia.size());

        for(int i = 0; i < limite; i++) {

            Mago m = copia.get(i);

            System.out.println(
                    (i + 1)
                    + ". "
                    + m.getNombre()
                    + " -> "
                    + m.calcularPuntaje()
            );
        }
    }
    
}