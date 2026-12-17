package cl.duoc.pictomart.model;



public abstract class Material implements CalcularEnvio {
    protected String codigo ;
    protected String nombre;
    protected String marca;
    protected String calidad;
    protected double precio;
    protected int stock;
    protected String estado;
    protected Cliente cliente;
    protected String tipo;


    public Material() {
    }

    public Material(String codigo, String nombre, String marca, String calidad, double precio, int stock, String estado, String tipo, Cliente cliente) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.calidad = calidad;
        this.precio = precio;
        this.stock = stock;
        this.estado = estado;
        this.tipo = tipo;
        this.cliente = cliente;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCalidad() {
        return calidad;
    }

    public void setCalidad(String calidad) {
        this.calidad = calidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Material{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", marca='" + marca + '\'' +
                ", calidad='" + calidad + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", estado='" + estado + '\'' +
                ", tipo='" + tipo + '\'' +
                ", cliente=" + cliente +
                '}';
    }

    public abstract double calcularPrecio ();

    @Override
    public double calcularCostoConEnvio() {
        double CalcularEnvio=calcularPrecio()+ ENVIO;
        return CalcularEnvio;

    }
    public abstract int getMinimoEnvio();
    public abstract int getMaximoCompra();

    public void validarCompra(int cantidad, boolean conEnvio) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        if (cantidad > stock) {
            throw new IllegalArgumentException("Solo hay " + stock + " en stock");
        }
        if (cantidad > getMaximoCompra()) {
            throw new IllegalArgumentException("El máximo de compra es " + getMaximoCompra());
        }
        if (conEnvio && cantidad < getMinimoEnvio()) {
            throw new IllegalArgumentException("El mínimo para envío es " + getMinimoEnvio());
        }
    }


}
