package cl.duoc.pictomart.model;

public class Lapiz extends Material{
    public String mina;
    public boolean esAcuarelable ;

    public Lapiz() {
    }

    public Lapiz(String codigo, String nombre, String marca, String calidad, double precio, int stock, String estado, String tipo, Cliente cliente, String mina, boolean esAcuarelable) {
        super(codigo, nombre, marca, calidad, precio, stock, estado, tipo, cliente);
        this.mina = mina;
        this.esAcuarelable = esAcuarelable;
    }

    public String getMina() {
        return mina;
    }

    public void setMina(String mina) {
        this.mina = mina;
    }

    public boolean isEsAcuarelable() {
        return esAcuarelable;
    }

    public void setEsAcuarelable(boolean esAcuarelable) {
        this.esAcuarelable = esAcuarelable;
    }

    @Override
    public String toString() {
        return super.toString()+"Lapiz{" +
                "mina='" + mina + '\'' +
                ", es_acuarelable='" + esAcuarelable + '\'' +
                '}';
    }
    public static final double PRECIO_BASE = 1500;
    @Override
    public double calcularPrecio() {
        double total = PRECIO_BASE;
        if (esAcuarelable) {
            total = total * 1.010;
        } else if ("DURA".equals(mina)) {
            total = total - 250;
        } else if ("CREMOSA".equals(mina)) {
            total = total + 500;
        }
        precio = total;
        return precio;
    }
    @Override public int getMinimoEnvio() { return 10; }
    @Override public int getMaximoCompra() { return 800; }


}
