package modelos;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

import logica.Combate;

public class AltoMando {

    private ArrayList<String> altoMando;

    private Jugador jugador;

    private ArrayList<Pokemon> pokedex;

    public AltoMando(Jugador jugador,
                     ArrayList<Pokemon> pokedex) {

        this.jugador = jugador;
        this.pokedex = pokedex;

        altoMando = new ArrayList<>();

        cargarAltoMando();
    }

    public void cargarAltoMando() {

        try {

            File archivo = new File("Alto Mando.txt");

            Scanner lector = new Scanner(archivo);

            while (lector.hasNextLine()) {

                altoMando.add(lector.nextLine());
            }

            lector.close();

        } catch (Exception e) {

            System.out.println("Error leyendo Alto Mando");
        }
    }

    public void desafioAltoMando() {

        if (jugador.getMedallas() < 8) {

            System.out.println(
                    "Necesitas las 8 medallas."
            );

            return;
        }

        System.out.println(
                "COMIENZA EL ALTO MANDO!"
        );

        for (String linea : altoMando) {

            String[] datos = linea.split(";");

            String nombreEntrenador = datos[1];

            System.out.println(
                    "\nTe enfrentas a "
                    + nombreEntrenador
            );

            for (int i = 2; i < datos.length; i++) {

                String nombrePokemon = datos[i];

                Pokemon rival =
                        buscarPokemon(nombrePokemon);

                System.out.println(
                        nombreEntrenador
                        + " envia a "
                        + rival.getNombre()
                );

                Pokemon jugadorActual =
                        elegirPokemonVivo();

                if (jugadorActual == null) {

                    System.out.println(
                            "Te quedaste sin pokemon..."
                    );

                    return;
                }

                boolean victoria =
                        Combate.combate(
                                jugadorActual,
                                rival
                        );

                if (!victoria) {

                    jugadorActual.setEstado(
                            "Debilitado"
                    );
                }
            }
        }

        System.out.println(
                "FELICIDADES!! HAS GANADO!"
        );
    }

    public Pokemon buscarPokemon(String nombre) {

        for (Pokemon p : pokedex) {

            if (p.getNombre().equalsIgnoreCase(nombre)) {

                return p;
            }
        }

        return null;
    }

    public Pokemon elegirPokemonVivo() {

        for (int i = 0;
             i < jugador.getPokemons().size()
                     && i < 6;
             i++) {

            Pokemon p =
                    jugador.getPokemons().get(i);

            if (p.getEstado().equals("Vivo")) {

                return p;
            }
        }

        return null;
    }
}