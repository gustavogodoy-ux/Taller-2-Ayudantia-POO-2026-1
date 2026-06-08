package objeto;

import java.util.ArrayList;

public class Mago {

    private String nombre;
    private ArrayList<Hechizo> hechizos;
    

    public Mago(String nombre) {
        this.nombre = nombre;
        hechizos = new ArrayList<>();
    }

    public void agregarHechizo(Hechizo h) {
        hechizos.add(h);
    }

    public double calcularPuntaje() {

        double total = 0;

        for(Hechizo h : hechizos) {
            total += h.calcularPuntaje();
        }

        return total;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Hechizo> getHechizos() {
        return hechizos;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
}