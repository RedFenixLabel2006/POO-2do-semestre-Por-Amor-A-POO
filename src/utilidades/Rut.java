package utilidades;

public class Rut {
    private long numero;
    private char dv;

    private Rut(Long numero, char dv){
        this.numero = numero;
        this.dv = dv;
    }
    public static Rut of(String rutStr){
        char dv = rutStr.charAt(rutStr.length());
        long numero = Long.parseLong(rutStr.substring(0, rutStr.length()-1));
        return new Rut(numero, dv);
    }

    @Override
    public String toString(){
        String num = String.valueOf(numero);
        StringBuilder sb = new StringBuilder(num);
        for (int i = sb.length() - 3; i > 0; i -= 3) {
            sb.insert(i, '.');
        }
        return  num + "-" + dv;
    }

}
