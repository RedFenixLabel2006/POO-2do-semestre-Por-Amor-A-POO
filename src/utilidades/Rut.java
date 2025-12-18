package utilidades;

import java.io.Serializable;
import java.util.Objects;

public class Rut implements Serializable {
    private long numero;
    private char dv;

    private Rut(Long numero, char dv){
        this.numero = numero;
        this.dv = dv;
    }
    public static Rut of(String rutStr) throws GestionHuertosException{

        while (true){

            if (rutStr.matches("^\\d{1,2}\\.\\d{3}\\.\\d{3}-[\\dkK]$")) {
                String rutStrCopia = rutStr.replace(".","").replace("-","");
                String numeroStr = rutStrCopia.substring(0, rutStrCopia.length()-1);
                char guion = rutStrCopia.charAt(rutStrCopia.length()-1);


                int suma = 0;
                int multiplicador = 2;
                for (int i = numeroStr.length() - 1; i >= 0; i--) {
                    suma += Character.getNumericValue(numeroStr.charAt(i)) * multiplicador;
                    multiplicador = (multiplicador == 7) ? 2 : multiplicador + 1;
                }

                int resto = 11- (suma % 11);
                char dvCalculado;
                if (resto == 11) {
                    dvCalculado = '0';
                } else if (resto == 10) {
                    dvCalculado = 'K';
                } else {
                    dvCalculado = (char) (resto + '0');
                }
                if (!(Character.toUpperCase(guion) == dvCalculado)) {
                    throw new GestionHuertosException("Digito verificador no perteneciente a este rut");
                } else{
                    rutStr.trim();
                    char dv = rutStr.charAt(rutStr.length()-1);
                    long numero = Long.parseLong(rutStr.substring(0, rutStr.length()-1).replace(".","").replace("-",""));
                    return new Rut(numero, dv);
                }
            } else{
                throw new GestionHuertosException("Formato de rut invalido");
            }
        }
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
