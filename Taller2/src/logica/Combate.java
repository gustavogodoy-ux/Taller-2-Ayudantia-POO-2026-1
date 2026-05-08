package logica;

import modelos.Pokemon;

public class Combate {

    public static boolean combate(
            Pokemon jugador,
            Pokemon rival) {

        int statsJugador =
                jugador.getStatsTotales();

        int statsRival =
                rival.getStatsTotales();

        System.out.println(
                jugador.getNombre()
                + " -> "
                + statsJugador
        );

        System.out.println(
                rival.getNombre()
                + " -> "
                + statsRival
        );

        if (statsJugador >= statsRival) {

            System.out.println(
                    jugador.getNombre()
                    + " gana!"
            );

            return true;

        } else {

            System.out.println(
                    rival.getNombre()
                    + " gana!"
            );

            return false;
        }
    }
}