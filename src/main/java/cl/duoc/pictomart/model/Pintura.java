package cl.duoc.pictomart.model;

public class Pintura extends Material {
    private int ml;
    private String tipoP;

    public Pintura() {
    }

    public Pintura(String codigo, String nombre, String marca, String calidad, double precio, int stock, String estado, String tipo, Cliente cliente, int ml, String tipoP) {
        super(codigo, nombre, marca, calidad, precio, stock, estado, tipo, cliente);
        setMl(ml);
        this.tipoP = tipoP;
    }

    public int getMl() {
        return ml;
    }

    public static final int ML_MINIMO=20;
    public static final int ML_MAXIMO=100;

    public void setMl(int ml) {
        if (ml<ML_MINIMO || ml> ML_MAXIMO){
            throw new IllegalArgumentException(
                    "Los ml deben estar entre 20 u 100 maximo"
            );
        }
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
    public static final double PRECIO_BASE = 2500;

    @Override
    public double calcularPrecio() {
        double total = PRECIO_BASE;
        if ("OLEO".equals(tipoP)) {
            total = total * 1.20;
        }
        if (ml > 20) {
            total = total + (ml - 20) * 60;
        }
        precio = total;
        return precio;
    }
    @Override public int getMinimoEnvio() { return 8; }
    @Override public int getMaximoCompra() { return 500; }

}
