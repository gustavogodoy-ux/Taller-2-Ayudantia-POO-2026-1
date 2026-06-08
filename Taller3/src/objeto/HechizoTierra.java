package objeto;

public class HechizoTierra extends Hechizo {

    private int mejoraDefensa;

    public HechizoTierra(String nombre,
                         int danio,
                         int mejoraDefensa) {

        super(nombre,"Tierra",danio);
        this.mejoraDefensa = mejoraDefensa;
    }
    public int getMejoraDefensa() {
        return mejoraDefensa;
    }

    @Override
    public double calcularPuntaje() {
        return (getDanio() * mejoraDefensa) / 2.0;
    }
}
