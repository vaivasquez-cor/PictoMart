package cl.duoc.pictomart.model;

import java.time.LocalDate;
import java.util.Date;

public class Cliente {
    private String rut;
    private String nombre;
    private String apellido;
    private String correo;
    private String domicilio;
    private LocalDate fechaOrden;

    public Cliente() {
    }

    public Cliente(String rut, String nombre, String apellido, String correo, String domicilio, LocalDate fechaOrden) {
        this.rut = rut;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.domicilio = domicilio;
        this.fechaOrden = fechaOrden;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public LocalDate getFechaOrden() {
        return fechaOrden;
    }

    public void setFechaOrden(LocalDate fechaOrden) {
        this.fechaOrden = fechaOrden;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "rut='" + rut + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", correo='" + correo + '\'' +
                ", domicilio='" + domicilio + '\'' +
                ", fechaOrden=" + fechaOrden +
                '}';
    }
}
