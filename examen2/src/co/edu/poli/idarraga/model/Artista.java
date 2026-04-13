package co.edu.poli.idarraga.model;

import java.io.Serializable;

public class Artista implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private int id;
    private String nombre;
    private String nacionalidad;

    public Artista(int id, String nombre, String nacionalidad) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getNacionalidad() { return nacionalidad; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }

    public boolean estaDisponible(String estado) {
        return estado.equalsIgnoreCase("activo");
    }

    public int calcularTrayectoria(int anoDebut) {
        return 2026 - anoDebut;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Nacionalidad: " + nacionalidad;
    }
}