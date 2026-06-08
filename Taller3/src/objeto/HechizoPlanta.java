package objeto;

public class HechizoPlanta extends Hechizo {

    private int duracionStun;
    private int cantidadPlantas;

    public HechizoPlanta(String nombre,
                         int danio,
                         int duracionStun,
                         int cantidadPlantas) {

        super(nombre,"Planta",danio);

        this.duracionStun = duracionStun;
        this.cantidadPlantas = cantidadPlantas;
    }
    public int getDuracionStun() {
        return duracionStun;
    }

    public int getCantidadPlantas() {
        return cantidadPlantas;
    }
    @Override
    public double calcularPuntaje() {
        return getDanio() +
               (duracionStun * cantidadPlantas);
    }
}
