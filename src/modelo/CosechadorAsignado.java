package modelo;

import utilidades.GestionHuertosException;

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
                              Cuadrilla cuadrilla, Cosechador cosechador) throws GestionHuertosException {
        this.desde = desde;
        this.hasta = hasta;
        this.meta = meta;
        this.cuadrilla = cuadrilla;
        this.cosechador = cosechador;
        pesajes = new ArrayList<>();
        this.cuadrilla.addCosechador(desde,hasta,meta,cosechador);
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
        return (pesajes.stream().mapToDouble(Pesaje::getCantidadKg).sum() * 100) / meta;
    }

    public int getNroPesajesImpagos(){
        return (int)pesajes.stream().filter(p -> !p.isPagado()).count();
    }

    public double getMontoPesajesImpagos(){
        return pesajes.stream().filter(p -> !p.isPagado()).mapToDouble(Pesaje:: getMonto).sum();
    }

    public int getNroPesajesPagos(){
        return (int)pesajes.stream().filter(Pesaje::isPagado).count();
    }

    public double getMontoPesajesPagos(){
        return pesajes.stream().filter(Pesaje::isPagado).mapToDouble(Pesaje::getMonto).sum();
    }
    public void addPesajes(Pesaje p)throws GestionHuertosException {
        if (pesajes.stream().anyMatch(ps -> ps.getId() == p.getId())) {
            throw new GestionHuertosException("Ya existe un pesaje con este ID");
        }
        //idea original pero es unchecked y el gestion es runtime q es checked
        //pesajes.stream().filter(ps -> ps.getId() == p.getId()).findAny().ifPresent(x -> {throw new GestionHuertosException("Ya existe un pesaje con este ID");});
        pesajes.add(p);
    }

    public Pesaje[] getPesajes(){
        return pesajes.toArray(new Pesaje[0]);
    }

}
