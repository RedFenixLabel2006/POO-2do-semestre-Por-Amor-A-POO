package modelo;

import utilidades.GestionHuertosException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;


public class CosechadorAsignado implements Serializable {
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
        double total = 0;
        for (Pesaje p : pesajes){
            total += p.getCantidadKg();
        }
        return (total*100)/meta;
    }

    public int getNroPesajesImpagos(){
        int impago=0;
        for(Pesaje p : pesajes){
            if (!p.isPagado()){
                impago++;
            }
        }
        return impago;
    }

    public double getMontoPesajesImpagos(){
        double total = 0;
        for (Pesaje  p : pesajes){
            if (!p.isPagado()){
                total += p.getMonto();
            }
        }
        return total;
    }

    public int getNroPesajesPagos(){
        int pagos = 0;
        for (Pesaje p : pesajes){
            if (p.isPagado()){
                pagos++;
            }
        }
        return pagos;
    }

    public double getMontoPesajesPagos(){
        double monto=0;
        for (Pesaje p: pesajes){
            if (p.isPagado()){
                monto += p.getMonto();
            }
        }
        return monto;
    }
    public void addPesajes(Pesaje p)throws GestionHuertosException {
        for (Pesaje ps : pesajes){
            if (ps.getId() == p.getId()){
                throw new GestionHuertosException("Ya existe un pesaje con este ID");
            }
        }
        pesajes.add(p);
    }

    public Pesaje[] getPesajes(){
        return pesajes.toArray(new Pesaje[0]);
    }

}
