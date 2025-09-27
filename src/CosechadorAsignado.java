import java.util.Date;

public class CosechadorAsignado {
    private Date desde;
    private Date hasta;
    private double meta;

    private Cuadrilla cuadrilla;
    private Cosechador cosechador;

    public CosechadorAsignado(Date desde, Date hasta, double meta,
                              Cuadrilla cuadrilla, Cosechador cosechador) {
        this.desde = desde;
        this.hasta = hasta;
        this.meta = meta;
        this.cuadrilla = cuadrilla;
        this.cosechador = cosechador;

        // Relación bidireccional
        this.cosechador.addAsignacion(this);
    }

    // Gets y sets
    public Date getDesde() {
        return desde;
    }

    public void setDesde(Date desde) {
        this.desde = desde;
    }

    public Date getHasta() {
        return hasta;
    }

    public void setHasta(Date hasta) {
        this.hasta = hasta;
    }

    public double getMeta() {
        return meta;
    }

    public void setMeta(double meta) {
        this.meta = meta;
    }

    public Cuadrilla getCuadrilla() {
        return cuadrilla;
    }

    public void setCuadrilla(Cuadrilla cuadrilla) {
        this.cuadrilla = cuadrilla;
    }

    public Cosechador getCosechador() {
        return cosechador;
    }

    public void setCosechador(Cosechador cosechador) {
        this.cosechador = cosechador;
    }
}
