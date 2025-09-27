import java.util.Date;

public class CosechadorAsignado {
    //Atributos
    private Date desde;
    private Date hasta;
    private double metaKilos;

    //Constructor
    public CosechadorAsignado(Date fIni, Date fFin, double meta, cuadrilla cuad, Cosechador cos){
        this.desde = fIni;
        this.hasta = fFin;
        this.metaKilos = meta;
        //falta cuad
        //falta cos
    }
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
    public double getMetaKilos() {
        return metaKilos;
    }
    public void setMetaKilos(double metaKilos) {
        this.metaKilos = metaKilos;
    }
    /*
    public Cuadrilla getCuadrilla(){

    }
    public Cosechador getCosechador(){

    }
    */
}
