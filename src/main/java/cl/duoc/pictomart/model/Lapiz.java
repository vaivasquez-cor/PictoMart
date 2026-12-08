package cl.duoc.pictomart.model;

public class Lapiz extends Material{
    public String mina;
    public String es_acuarelable ;

    public Lapiz() {
    }

    public Lapiz(String codigo, String nombre, String marca, String calidad, double precio, int stock, String estado, String mina, String es_acuarelable) {
        super(codigo, nombre, marca, calidad, precio, stock, estado);
        this.mina = mina;
        this.es_acuarelable = es_acuarelable;
    }

    public String getMina() {
        return mina;
    }

    public void setMina(String mina) {
        this.mina = mina;
    }

    public String getEs_acuarelable() {
        return es_acuarelable;
    }

    public void setEs_acuarelable(String es_acuarelable) {
        this.es_acuarelable = es_acuarelable;
    }

    @Override
    public String toString() {
        return super.toString()+"Lapiz{" +
                "mina='" + mina + '\'' +
                ", es_acuarelable='" + es_acuarelable + '\'' +
                '}';
    }
}
