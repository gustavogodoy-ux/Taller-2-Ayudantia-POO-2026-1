package modelos;

import java.util.ArrayList;

public class Jugador {
	String nombre;
	private int medallas;
    private ArrayList<Pokemon> pokemons;

    // Constructor
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.medallas = 0;
        this.pokemons = new ArrayList<>();
    }
    public String getNombre() {
        return nombre;
    }

    public int getMedallas() {
        return medallas;
    }

    public void sumarMedalla() {
        medallas++;
    }

    public ArrayList<Pokemon> getPokemons() {
        return pokemons;
    }

    public void agregarPokemon(Pokemon p) {

        for (Pokemon poke : pokemons) {
            if (poke.getNombre().equalsIgnoreCase(p.getNombre())) {
                System.out.println("Ya tienes ese pokemon.");
                return;
            }
        }

        pokemons.add(p);

        System.out.println(p.getNombre() + " agregado al equipo!");
    }
    
    public void mostrarEquipo() {

        if (pokemons.isEmpty()) {
            System.out.println("No tienes pokemons.");
            return;
        }

        System.out.println("Equipo actual:");

        for (int i = 0; i < pokemons.size() && i < 6; i++) {
            System.out.println((i + 1) + ") " + pokemons.get(i));
        }
    }

    public void curarPokemons() {

        for (Pokemon p : pokemons) {
            p.setEstado("Vivo");
        }

        System.out.println("Todos los pokemon fueron curados.");
    }
}