import java.sql.Date;

public class Entrada {
    private int conciertoId;
    private String comprador;
    private int cantidad;
    private Date fecha;

    public Entrada(int conciertoId, String comprador, int cantidad, Date fecha) {
        this.conciertoId = conciertoId;
        this.comprador = comprador;
        this.cantidad = cantidad;
        this.fecha = fecha;
    }

    public int getConciertoId() { return conciertoId; }
    public String getComprador() { return comprador; }
    public int getCantidad() { return cantidad; }
    public Date getFecha() { return fecha; }
}