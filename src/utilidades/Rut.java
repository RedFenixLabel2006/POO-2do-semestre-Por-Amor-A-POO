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
        String[] rutPre = null;
        int u = 0;
        for(int i = 0; i < rutChars.length; i++){
            if(!Character.isDigit(rutChars[i]) || rutChars[i] == '-' || rutChars[i] == '.' || rutChars[i] == 'K' || rutChars[i] == 'k') {
                throw new GestionHuertosException("El rut entregado no es valido");
                // ns si en el uml esta esta excepcion pero para guiarse
            }
            if(!(rutChars[i] == '.')){
                rutPre[u] = String.valueOf(rutChars[i]);
                u++;
            }
        }
        String numeroStr = null;
        for(int j = 0; j < rutPre.length; j++){
            numeroStr =  numeroStr + rutPre[j];
        }

        char dv = rutChars[rutChars.length -1];

        Long numeroLong = Long.parseLong(numeroStr);
        Rut r = new Rut(numeroLong, dv);
        return r;
    }
    @Override
    public String toString(){
        String rutS = String.valueOf(numero);
        char[] charRut = rutS.toCharArray();
        if(charRut.length == 7){
            return charRut[0]+charRut[1]+"."+ charRut[2]+charRut[3]+charRut[4]+"."+ charRut[5]+charRut[6]+charRut[7]+"-" + dv;
        }
        if(charRut.length == 6){
            return charRut[0]+"."+ charRut[1]+charRut[2]+charRut[3]+"."+ charRut[4]+charRut[5]+charRut[6]+"-" + dv;
        }
        return  null;
    }

}
