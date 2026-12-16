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

    @Override
    public double calcularPrecio() {
        return super.precio=1500;
    }
}
