import java.util.Date;

public class Cosechador extends Persona {
    private Date fechaNacimiento;

    public Cosechador() {
        super(rut,nombre,email,Direccion);
        this.fechaNacimiento = new Date();
    }
    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }
    public void setFechaNacimiento(Date fNac) {
        this.fechaNacimiento = fNac;
    }
    /*
    public void addCuadrilla(CosechadorAsignado cosAs){

    }
    public cuadrilla[] getCuadrillas(){

    }
    */
}
