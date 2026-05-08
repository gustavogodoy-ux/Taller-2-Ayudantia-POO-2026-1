package modelos;

public class Pokemon {
	 	private String nombre;
	    private String habitat;
	    private double aparicion;

	    private int vida;
	    private int ataque;
	    private int defensa;
	    private int ataqueEspecial;
	    private int defensaEspecial;
	    private int velocidad;

	    private String tipo;
	    private String estado;

	    public Pokemon(String nombre, String habitat, double aparicion,
	                   int vida, int ataque, int defensa,
	                   int ataqueEspecial, int defensaEspecial,
	                   int velocidad, String tipo) {

	        this.nombre = nombre;
	        this.habitat = habitat;
	        this.aparicion = aparicion;

	        this.vida = vida;
	        this.ataque = ataque;
	        this.defensa = defensa;
	        this.ataqueEspecial = ataqueEspecial;
	        this.defensaEspecial = defensaEspecial;
	        this.velocidad = velocidad;

	        this.tipo = tipo;
	        this.estado = "Vivo";
	    }

	    public int getStatsTotales() {
	        return vida + ataque + defensa +
	                ataqueEspecial + defensaEspecial + velocidad;
	    }

	    public String getNombre() {
	        return nombre;
	    }

	    public String getHabitat() {
	        return habitat;
	    }

	    public double getAparicion() {
	        return aparicion;
	    }

	    public String getTipo() {
	        return tipo;
	    }

	    public String getEstado() {
	        return estado;
	    }

	    public void setEstado(String estado) {
	        this.estado = estado;
	    }

	    @Override
	    public String toString() {
	        return nombre + "|" + tipo +
	                "|Stats totales: " + getStatsTotales();
	    }
	}
