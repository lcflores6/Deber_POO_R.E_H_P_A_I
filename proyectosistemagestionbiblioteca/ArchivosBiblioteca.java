package proyectosistemagestionbiblioteca;

public abstract class ArchivosBiblioteca  {
    protected String titulo;
    protected String autor;
    protected int anioPublicacion;

    public ArchivosBiblioteca() {
    }

    public ArchivosBiblioteca(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
    }    

    public abstract void calcularMulta(int diasRetraso) throws Exception;
    public abstract void mostrarInformacion();
    
}
