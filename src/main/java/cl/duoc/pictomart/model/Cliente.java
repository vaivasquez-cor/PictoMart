package cl.duoc.pictomart.model;

import java.time.LocalDate;
import java.util.Date;

public class Cliente {
    private String rut;
    private String nombreC;
    private String apellido;
    private String correo;
    private String domicilio;
    private LocalDate fechaOrden;

    public Cliente() {
    }

    public Cliente(String rut, String nombreC, String apellido, String correo, String domicilio, LocalDate fechaOrden) {
        this.rut = rut;
        this.nombreC = nombreC;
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

    public String getNombreC() {
        return nombreC;
    }

    public void setNombreC(String nombreC) {
        this.nombreC = nombreC;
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
                ", nombre='" + nombreC + '\'' +
                ", apellido='" + apellido + '\'' +
                ", correo='" + correo + '\'' +
                ", domicilio='" + domicilio + '\'' +
                ", fechaOrden=" + fechaOrden +
                '}';
    }
}
