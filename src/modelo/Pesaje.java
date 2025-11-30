package modelo;
import utilidades.Calidad;

import java.io.Serializable;
import java.time.LocalDateTime;
public class Pesaje implements Serializable {
    private int id;
    private double cantidadKg;
    private Calidad calidad;
    private LocalDateTime fechaHora;
    private double precioKg;

    private CosechadorAsignado cosechadorAsignado;
    private PagoPesaje pagoPesaje;
    public Pesaje(int id, double cant, Calidad cal, LocalDateTime fechaHora, CosechadorAsignado cosechadorAsignado) {
        this.id = id;
        this.cantidadKg = cant;
        this.calidad = cal;
        this.fechaHora = fechaHora;
        this.cosechadorAsignado = cosechadorAsignado;

    }

    public int getId() {
        return id;
    }

    public double getCantidadKg() {
        return cantidadKg;
    }

    public Calidad getCalidad() {
        return calidad;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public double getPrecioKg() {

        precioKg = cosechadorAsignado.getCuadrilla().getPlanCosecha().getPrecioBaseKilo();
        return precioKg;
    }
    public double getMonto() {
        double total = getPrecioKg()*cantidadKg;
        switch (calidad) {
            case SUFICIENTE -> total *= 0.8;
            case DEFICIENTE -> total *= 0.6;
        }
        return total;

    }
    public CosechadorAsignado getCosechadorAsignado() {
        return cosechadorAsignado;
    }

    public void setPago(PagoPesaje pago) {
        this.pagoPesaje = pago;
    }
    public PagoPesaje getPagoPesaje() {
        return pagoPesaje;
    }
    public boolean isPagado() {
        return pagoPesaje != null;
    }
}

