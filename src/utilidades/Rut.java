package utilidades;

import java.util.Objects;

public class Rut {
    private long numero;
    private char dv;

    private Rut(Long numero, char dv){
        this.numero = numero;
        this.dv = dv;
    }
    public static Rut of(String rutStr){
        rutStr.trim();
        char dv = rutStr.charAt(rutStr.length()-1);
        long numero = Long.parseLong(rutStr.substring(0, rutStr.length()-1).replace(".","").replace("-",""));
        return new Rut(numero, dv);
    }

    @Override
    public String toString(){
        String num = String.valueOf(numero);
        StringBuilder sb = new StringBuilder(num);
        for (int i = sb.length() - 3; i > 0; i -= 3) {
            sb.insert(i, '.');
        }
        return  sb + "-" + dv;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Rut rut = (Rut) obj;
        return numero == rut.numero && dv == rut.dv;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero, dv);
    }
}
