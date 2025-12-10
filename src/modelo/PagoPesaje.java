package modelo;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PagoPesaje implements Serializable {
    private int id;
    private LocalDate fecha;
    private List<Pesaje> pesajes;

    public PagoPesaje(int id, LocalDate fecha,  List<Pesaje> pesaje) {
        this.id = id;
        this.fecha = fecha;
        this.pesajes = pesaje;
        pesajes.forEach(p -> p.setPago(this));
    }

    public int getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }
    public double getMonto(){
        return pesajes.stream().mapToDouble(Pesaje::getMonto).sum();
    }
    public Pesaje[] getPesajes(){
        return pesajes.toArray(new Pesaje[0]);
    }
}
