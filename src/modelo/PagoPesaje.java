package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PagoPesaje {
    private int id;
    private LocalDate fecha;
    private List<Pesaje> pesajes = new ArrayList<>();

    public PagoPesaje(int id, LocalDate fecha,  List<Pesaje> pesaje) {
        this.id = id;
        this.fecha = fecha;
        this.pesajes = pesaje;
    }

    public int getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }
    public double getMonto(){
        return 0.01;
    }
    public Pesaje[] getPesajes(){
        return pesajes.toArray(new Pesaje[pesajes.size()]);
    }
}
