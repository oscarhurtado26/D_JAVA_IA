package ejemplosClase;
public class Libro { 
    private String titulo;
    private String autor;
    int paginas;

    String descripcion() {
        return titulo + " de " + autor + " (" + paginas + " paginas)";
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    @Override
    public String toString() {
        return "titulo " + titulo + " | autor" + autor + "  | paginas " + paginas;
    }
    
}
