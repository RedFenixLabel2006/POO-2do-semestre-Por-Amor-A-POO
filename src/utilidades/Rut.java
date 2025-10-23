package utilidades;

public class Rut {
    private String rut;

    public Rut(String rut) {
        this.rut = rut;
    }

    public String getRut() {
        return rut;
    }

    @Override
    public String toString() {
        return rut;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Rut other = (Rut) obj;
        return rut.equalsIgnoreCase(other.rut);
    }

    @Override
    public int hashCode() {
        return rut.toLowerCase().hashCode();
    }
}
