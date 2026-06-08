package objeto;

public class HechizoAgua extends Hechizo {

    private int heal;
    private int presion;

    public HechizoAgua(String nombre,
                       int danio,
                       int heal,
                       int presion) {

        super(nombre,"Agua",danio);

        this.heal = heal;
        this.presion = presion;
    }
    public int getHeal() {
        return heal;
    }

    public int getPresion() {
        return presion;
    }
    @Override
    public double calcularPuntaje() {
        return (getDanio() + heal + presion) * 2;
    }
}
