package utilidades;

public class Rut {
    private long numero;
    private char dv;

    private Rut(Long numero, char dv){
        this.numero = numero;
        this.dv = dv;
    }
    public static Rut of(String rutStr)throws GestionHuertosException {
        char[] rutChars = rutStr.toCharArray();
        for(int i = 0; i < rutChars.length; i++){
            if(!Character.isDigit(rutChars[i]) || rutChars[i] == '-'){
                throw new GestionHuertosException("El rut entregado no es valido");
                // ns si en el uml esta esta excepcion pero para guiarse
            }
        }
        char dv = rutChars[rutChars.length-1];
        String numeroStr = null;
        for(int i = 0; i < rutChars.length-1; i++){
            numeroStr = numeroStr + rutChars[i];
        }
        Long numeroLong = Long.parseLong(numeroStr);
        Rut r = new Rut(numeroLong, dv);
        return r;
    }
    @Override
    public String toString(){
        return  numero + "-" + dv;
    }

}
