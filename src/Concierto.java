import java.sql.Date;

public class Concierto {
    private int artistaId;
    private Date fecha;
    private String lugar;
    private double precio;

    public Concierto(int artistaId, Date fecha, String lugar, double precio) {
        this.artistaId = artistaId;
        this.fecha = fecha;
        this.lugar = lugar;
        this.precio = precio;
    }

    public int getArtistaId() { return artistaId; }
    public Date getFecha() { return fecha; }
    public String getLugar() { return lugar; }
    public double getPrecio() { return precio; }
}