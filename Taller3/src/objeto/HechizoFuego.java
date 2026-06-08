package objeto;

public class HechizoFuego extends Hechizo {

    private int duracionQuemadura;

    public HechizoFuego(String nombre, int danio,
                        int duracionQuemadura) {

        super(nombre, "Fuego", danio);
        this.duracionQuemadura = duracionQuemadura;
    }
    public int getDuracionQuemadura() {
        return duracionQuemadura;
    }

    @Override
    public double calcularPuntaje() {
        return getDanio() * duracionQuemadura;
    }
}
