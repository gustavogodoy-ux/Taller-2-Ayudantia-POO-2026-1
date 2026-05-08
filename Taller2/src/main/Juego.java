package main;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import modelos.AltoMando;
import modelos.Gimnasio;
import modelos.Jugador;
import modelos.Pokemon;

public class Juego {
	 private Jugador jugador;

	    private ArrayList<Pokemon> pokedex;
	    private ArrayList<String> habitats;
	    private Gimnasio gimnasio;
	    private AltoMando altoMando;

	    private Scanner sc;

	    public Juego() {

	        pokedex = new ArrayList<>();
	        habitats = new ArrayList<>();

	        sc = new Scanner(System.in);

	        cargarHabitats();
	        cargarPokedex();
	    }

	    public void iniciar() {

	        int opcion;

	        do {

	            System.out.println("1) Continuar");
	            System.out.println("2) Nueva Partida");
	            System.out.println("3) Salir");

	            opcion = sc.nextInt();
	            sc.nextLine();

	            switch (opcion) {

	                case 1:
	                    cargarPartida();
	                    menuPrincipal();
	                    break;

	                case 2:
	                    nuevaPartida();
	                    menuPrincipal();
	                    break;

	                case 3:
	                    System.out.println("Adios entrenador.");
	                    break;
	            }

	        } while (opcion != 3);
	    }

	    public void nuevaPartida() {

	        System.out.println(
	                "Ingrese nombre:"
	        );

	        String nombre = sc.nextLine();

	        jugador = new Jugador(nombre);

	        gimnasio =
	            new Gimnasio(
	                    jugador,
	                    pokedex
	            );

	        altoMando =
	            new AltoMando(
	                    jugador,
	                    pokedex
	            );

	        System.out.println(
	                "Bienvenido " + nombre
	        );
	    }
	    public void menuPrincipal() {

	        int opcion;

	        do {

	            System.out.println("\n1) Revisar equipo");
	            System.out.println("2) Salir a capturar");
	            System.out.println("3) Acceso al PC (cambiar Pokémon del equipo)");
	            System.out.println("4) Retar un gimnasio.");
	            System.out.println("5) Desafío al Alto Mando");
	            System.out.println("6) Curar Pokémon");
	            System.out.println("7) Guardar");
	            System.out.println("8) Guardar y salir");

	            opcion = sc.nextInt();

	            switch (opcion) {

	                case 1:
	                    jugador.mostrarEquipo();
	                    break;

	                case 2:
	                    capturarPokemon();
	                    break;
	                case 3:
	                    capturarPokemon();
	                    break;
	                case 4:
	                	gimnasio.retarGimnasio();
	                    break;
	                
	                case 5:
	                    altoMando.desafioAltoMando();
	                    break;
	                    
	                case 6:
	                    jugador.curarPokemons();
	                    break;
	                case 7:
	                    guardarPartida();
	                    System.out.println("Guardado.");
	                    break;

	                case 8:
	                    guardarPartida();
	                    System.out.println("Guardado.");
	                    break;
	            }

	        } while (opcion != 8);
	    }

	    public void capturarPokemon() {

	        System.out.println("Zonas:");

	        for (int i = 0; i < habitats.size(); i++) {
	            System.out.println((i + 1) + ") " + habitats.get(i));
	        }

	        int opcion = sc.nextInt();

	        String zona = habitats.get(opcion - 1);

	        ArrayList<Pokemon> posibles = new ArrayList<>();

	        for (Pokemon p : pokedex) {

	            if (p.getHabitat().equalsIgnoreCase(zona)) {
	                posibles.add(p);
	            }
	        }

	        Random random = new Random();

	        Pokemon encontrado =
	                posibles.get(random.nextInt(posibles.size()));

	        System.out.println("Ha aparecido "
	                + encontrado.getNombre());

	        System.out.println("1) Capturar");
	        System.out.println("2) Huir");

	        int eleccion = sc.nextInt();

	        if (eleccion == 1) {

	            jugador.agregarPokemon(encontrado);

	        } else {

	            System.out.println("Huiste.");
	        }
	    }

	    public void cargarHabitats() {

	        try {

	            File archivo = new File("Habitats.txt");

	            Scanner lector = new Scanner(archivo);

	            while (lector.hasNextLine()) {

	                habitats.add(lector.nextLine());
	            }
	            lector.close();

	        } catch (Exception e) {

	            System.out.println("Error habitats.");
	        }
	    }

	    public void cargarPokedex() {

	        try {

	            File archivo = new File("Pokedex.txt");

	            Scanner lector = new Scanner(archivo);

	            while (lector.hasNextLine()) {

	                String linea = lector.nextLine();

	                String[] datos = linea.split(";");

	                Pokemon p = new Pokemon(
	                        datos[0],
	                        datos[1],
	                        Double.parseDouble(datos[2]),
	                        Integer.parseInt(datos[3]),
	                        Integer.parseInt(datos[4]),
	                        Integer.parseInt(datos[5]),
	                        Integer.parseInt(datos[6]),
	                        Integer.parseInt(datos[7]),
	                        Integer.parseInt(datos[8]),
	                        datos[9]
	                );

	                pokedex.add(p);
	            }
	            lector.close();
	        } catch (FileNotFoundException e) {

	            System.out.println("No se encontro pokedex.");
	        }
	    }

	    public void guardarPartida() {

	        try {

	            BufferedWriter writer =
	                    new BufferedWriter(
	                            new FileWriter(
	                                    "Registros.txt"
	                            )
	                    );

	            writer.write(
	                    jugador.getNombre()
	                    + ";"
	                    + jugador.getMedallas()
	            );

	            writer.newLine();

	            for (Pokemon p :
	                    jugador.getPokemons()) {

	                writer.write(
	                        p.getNombre()
	                        + ";"
	                        + p.getEstado()
	                );

	                writer.newLine();
	            }

	            writer.close();

	            System.out.println(
	                    "Partida guardada."
	            );

	        } catch (Exception e) {

	            System.out.println(
	                    "Error guardando partida."
	            );
	        }
	    }
	    public Pokemon buscarPokemon(
	            String nombre) {

	        for (Pokemon p : pokedex) {

	            if (p.getNombre()
	                    .equalsIgnoreCase(nombre)) {

	                return p;
	            }
	        }

	        return null;
	    }

	    public void cargarPartida() {

	        try {

	            File archivo =
	                    new File("Registros.txt");

	            Scanner lector =
	                    new Scanner(archivo);

	            if (lector.hasNextLine()) {

	                String linea =
	                        lector.nextLine();

	                String[] datos =
	                        linea.split(";");

	                String nombre =
	                        datos[0];

	                int medallas =
	                        Integer.parseInt(
	                                datos[1]
	                        );

	                jugador =
	                        new Jugador(nombre);

	                for (int i = 0;
	                     i < medallas;
	                     i++) {

	                    jugador.sumarMedalla();
	                }
	            }

	            while (lector.hasNextLine()) {

	                String linea =
	                        lector.nextLine();

	                String[] datos =
	                        linea.split(";");

	                String nombrePokemon =
	                        datos[0];

	                String estado =
	                        datos[1];

	                Pokemon p = buscarPokemon(nombrePokemon);

	                if (p != null) {

	                    p.setEstado(estado);

	                    jugador
	                            .getPokemons()
	                            .add(p);
	                }
	            }

	            lector.close();

	            gimnasio =
	                    new Gimnasio(
	                            jugador,
	                            pokedex
	                    );

	            altoMando =
	                    new AltoMando(
	                            jugador,
	                            pokedex
	                    );

	            System.out.println(
	                    "Partida cargada."
	            );

	        } catch (Exception e) {

	            System.out.println(
	                    "Error cargando partida."
	            );
	        }
	    }
}
