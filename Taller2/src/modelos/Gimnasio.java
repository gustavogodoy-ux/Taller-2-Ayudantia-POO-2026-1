package modelos;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

import logica.Combate;

public class Gimnasio {

    private ArrayList<String> gimnasios;

    private Jugador jugador;

    private ArrayList<Pokemon> pokedex;

    private Scanner sc;

    public Gimnasio(
            Jugador jugador,
            ArrayList<Pokemon> pokedex) {

        this.jugador = jugador;
        this.pokedex = pokedex;

        gimnasios = new ArrayList<>();

        sc = new Scanner(System.in);

        cargarGimnasios();
    }

    public void cargarGimnasios() {

        try {

            File archivo =
                    new File("Gimnasios.txt");

            Scanner lector =
                    new Scanner(archivo);

            while (lector.hasNextLine()) {

                gimnasios.add(
                        lector.nextLine()
                );
            }

            lector.close();

        } catch (Exception e) {

            System.out.println(
                    "Error cargando gimnasios."
            );
        }
    }

    public void retarGimnasio() {

        System.out.println(
                "\nA cual lider deseas retar?"
        );

        for (int i = 0;
             i < gimnasios.size();
             i++) {

            String[] datos =
                    gimnasios.get(i).split(";");

            System.out.println(
                    (i + 1)
                    + ") "
                    + datos[1]
                    + " - Estado: "
                    + datos[2]
            );
        }

        System.out.println(
                (gimnasios.size() + 1)
                + ") Volver"
        );

        int opcion = sc.nextInt();

        if (opcion == gimnasios.size() + 1) {

            return;
        }

        int indice = opcion - 1;

        if (indice > jugador.getMedallas()) {

            System.out.println(
                    "Debes derrotar "
                    + "los gimnasios anteriores."
            );

            return;
        }

        batallaGimnasio(indice);
    }

    public void batallaGimnasio(int indice) {

        String[] datos =
                gimnasios.get(indice).split(";");

        String lider = datos[1];

        System.out.println(
                "\nDesafiando a "
                + lider
        );

        for (int i = 4;
             i < datos.length;
             i++) {

            String nombrePokemon =
                    datos[i];

            Pokemon rival =
                    buscarPokemon(nombrePokemon);

            System.out.println(
                    lider
                    + " envia a "
                    + rival.getNombre()
            );

            Pokemon jugadorActual =
                    elegirPokemonVivo();

            if (jugadorActual == null) {

                System.out.println(
                        "No tienes pokemon vivos."
                );

                return;
            }

            boolean victoria =
                    menuCombate(
                            jugadorActual,
                            rival
                    );

            if (!victoria) {

                System.out.println(
                        "Has perdido..."
                );

                return;
            }
        }

        System.out.println(
                "Has derrotado a "
                + lider
        );

        jugador.sumarMedalla();

        datos[2] = "Derrotado";

        gimnasios.set(
                indice,
                String.join(";", datos)
        );
    }

    public boolean menuCombate(
            Pokemon jugadorPoke,
            Pokemon rival) {

        while (true) {

            System.out.println(
                    "\n1) Atacar"
            );

            System.out.println(
                    "2) Cambiar pokemon"
            );

            System.out.println(
                    "3) Rendirse"
            );

            int opcion = sc.nextInt();

            switch (opcion) {

                case 1:

                    boolean resultado =
                            Combate.combate(
                                    jugadorPoke,
                                    rival
                            );

                    if (!resultado) {

                        jugadorPoke.setEstado(
                                "Debilitado"
                        );
                    }

                    return resultado;

                case 2:

                    jugadorPoke =
                            cambiarPokemon();

                    break;

                case 3:

                    System.out.println(
                            "Te rendiste."
                    );

                    return false;
            }
        }
    }

    public Pokemon cambiarPokemon() {

        System.out.println(
                "\nTu equipo:"
        );

        for (int i = 0;
             i < jugador.getPokemons().size()
                     && i < 6;
             i++) {

            Pokemon p =
                    jugador.getPokemons().get(i);

            System.out.println(
                    (i + 1)
                    + ") "
                    + p.getNombre()
                    + " - "
                    + p.getEstado()
            );
        }

        int opcion = sc.nextInt();

        return jugador
                .getPokemons()
                .get(opcion - 1);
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

    public Pokemon elegirPokemonVivo() {

        for (int i = 0;
             i < jugador.getPokemons().size()
                     && i < 6;
             i++) {

            Pokemon p =
                    jugador.getPokemons().get(i);

            if (p.getEstado()
                    .equals("Vivo")) {

                return p;
            }
        }

        return null;
    }
}
