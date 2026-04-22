public class Artista {
    private int id;
    private String nombre;
    private String genero;
    private String pais;

    public Artista(String nombre, String genero, String pais) {
        this.nombre = nombre;
        this.genero = genero;
        this.pais = pais;
    }

    public String getNombre() { return nombre; }
    public String getGenero() { return genero; }
    public String getPais() { return pais; }
}