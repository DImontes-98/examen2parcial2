package co.edu.poli.idarraga.model;

public class Escultura extends ObrasDeArte {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String material;

    public Escultura(String codigo, String titulo, String fechaCreacion,
                     String dimensiones, Artista artista, String material) {
        super(codigo, titulo, fechaCreacion, dimensiones, artista);
        this.material = material;
    }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    public boolean requiereRestaurar(String ultRestauracion) {
        int anio = Integer.parseInt(ultRestauracion);
        return (2025 - anio) > 10;
    }

    @Override
    public String generarResumen() {
        return "ESCULTURA | Codigo: " + getCodigo() + " | Titulo: " + getTitulo() +
               " | Fecha: " + getFechaCreacion() + " | Dimensiones: " + getDimensiones() +
               " | Material: " + material + " | Artista: " + getArtista().getNombre();
    }
}