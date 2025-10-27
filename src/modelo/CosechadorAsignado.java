package modelo;

import java.time.LocalDate;

public class CosechadorAsignado {
    private LocalDate desde;
    private LocalDate hasta;
    private double meta;

    private Cuadrilla cuadrilla;
    private Cosechador cosechador;

    public CosechadorAsignado(LocalDate desde, LocalDate hasta, double meta,
                              Cuadrilla cuadrilla, Cosechador cosechador) {
        this.desde = desde;
        this.hasta = hasta;
        this.meta = meta;
        this.cuadrilla = cuadrilla;
        this.cosechador = cosechador;

        this.cosechador.addAsignacion(this);
        this.cuadrilla.addAsignacion(this);
    }

    public LocalDate getDesde() {
        return desde;
    }

    public void setDesde(LocalDate desde) {
        this.desde = desde;
    }

    public LocalDate getHasta() {
        return hasta;
    }

    public void setHasta(LocalDate hasta) {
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

    public Cosechador getCosechador() {
        return cosechador;
    }
}