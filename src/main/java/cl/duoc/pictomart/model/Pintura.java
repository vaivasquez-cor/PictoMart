package cl.duoc.pictomart.model;

public class Pintura extends Material {
    private int ml;
    private String tipoP;

    public Pintura() {
    }

    public Pintura(String codigo, String nombre, String marca, String calidad, double precio, int stock, String estado, String tipo, Cliente cliente, int ml, String tipoP) {
        super(codigo, nombre, marca, calidad, precio, stock, estado, tipo, cliente);
        this.ml = ml;
        this.tipoP = tipoP;
    }

    public int getMl() {
        return ml;
    }

    public void setMl(int ml) {
        this.ml = ml;
    }

    public String getTipoP() {
        return tipoP;
    }

    public void setTipoP(String tipoP) {
        this.tipoP = tipoP;
    }

    @Override
    public String toString() {
        return super.toString()+ "Pintura{" +
                "ml=" + ml +
                ", tipoP='" + tipoP + '\'' +
                '}';
    }

    @Override
    public double calcularPrecio() {
        return super.precio=2500;
    }
}
