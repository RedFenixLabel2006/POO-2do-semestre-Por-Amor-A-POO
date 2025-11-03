package modelo;

import java.time.LocalDate;
import java.util.ArrayList;


public class CosechadorAsignado {
    private LocalDate desde;
    private LocalDate hasta;
    private double meta;

    private Cuadrilla cuadrilla;
    private Cosechador cosechador;
    private ArrayList<Pesaje> pesajes;

    public CosechadorAsignado(LocalDate desde, LocalDate hasta, double meta,
                              Cuadrilla cuadrilla, Cosechador cosechador) {
        this.desde = desde;
        this.hasta = hasta;
        this.meta = meta;
        this.cuadrilla = cuadrilla;
        this.cosechador = cosechador;
        pesajes = new ArrayList<>();

        this.cosechador.addCuadrilla(this);
    }

    // Gets y sets
    public LocalDate getDesde() {
        return desde;
    }


    public LocalDate getHasta() {
        return hasta;
    }


    public double getMetaKilos() {
        return meta;
    }

    public Cuadrilla getCuadrilla() {
        return cuadrilla;
    }

    public Cosechador getCosechador() {
        return cosechador;
    }

    public double getCumplimientoMeta(){

    }

    public int getNroPesajesImpagos(){

    }

    public double getMontoPesajesImpagos(){

    }

    public int getNroPesajesPagos(){

    }

    public double getMontoPesajesPagos(){

    }
    public void addPesajes(){

    }

    public Pesaje[] getPesajes(){
        return pesajes.toArray(new Pesaje[0]);
    }

}
