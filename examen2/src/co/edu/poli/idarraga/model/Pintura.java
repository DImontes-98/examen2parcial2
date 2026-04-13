package co.edu.poli.idarraga.model;

public class Pintura extends ObrasDeArte {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String tecnica;

    public Pintura(String codigo, String titulo, String fechaCreacion,
                   String dimensiones, Artista artista, String tecnica) {
        super(codigo, titulo, fechaCreacion, dimensiones, artista);
        this.tecnica = tecnica;
    }

    public String getTecnica() { return tecnica; }
    public void setTecnica(String tecnica) { this.tecnica = tecnica; }

    public String calcularDurabilidad(String vencimiento) {
        if (tecnica.equalsIgnoreCase("oleo")) {
            return "Alta durabilidad, vence: " + vencimiento;
        } else if (tecnica.equalsIgnoreCase("acuarela")) {
            return "Durabilidad media, vence: " + vencimiento;
        } else {
            return "Durabilidad desconocida, vence: " + vencimiento;
        }
    }

    @Override
    public String generarResumen() {
        return "PINTURA | Codigo: " + getCodigo() + " | Titulo: " + getTitulo() +
               " | Fecha: " + getFechaCreacion() + " | Dimensiones: " + getDimensiones() +
               " | Tecnica: " + tecnica + " | Artista: " + getArtista().getNombre();
    }
}