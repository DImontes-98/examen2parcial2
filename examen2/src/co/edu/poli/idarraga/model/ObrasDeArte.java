package co.edu.poli.idarraga.model;

import java.io.Serializable;

public abstract class ObrasDeArte implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String codigo;
    private String titulo;
    private String fechaCreacion;
    private String dimensiones;
    private Artista artista;

    public ObrasDeArte(String codigo, String titulo, String fechaCreacion, 
                      String dimensiones, Artista artista) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.fechaCreacion = fechaCreacion;
        this.dimensiones = dimensiones;
        this.artista = artista;
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public String getFechaCreacion() { return fechaCreacion; }
    public String getDimensiones() { return dimensiones; }
    public Artista getArtista() { return artista; }

    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setFechaCreacion(String fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public void setDimensiones(String dimensiones) { this.dimensiones = dimensiones; }
    public void setArtista(Artista artista) { this.artista = artista; }

    public int calcularAntiguedad(int anioActual) {
        return anioActual - Integer.parseInt(fechaCreacion);
    }

    public boolean validarCodigo(String codigo) {
        return codigo != null && !codigo.isEmpty();
    }

    public abstract String generarResumen();
}