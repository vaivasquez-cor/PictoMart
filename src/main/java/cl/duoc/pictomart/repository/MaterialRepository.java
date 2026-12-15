package cl.duoc.pictomart.repository;

import cl.duoc.pictomart.model.Cliente;
import cl.duoc.pictomart.model.Lapiz;
import cl.duoc.pictomart.model.Material;
import cl.duoc.pictomart.model.Pintura;
import cl.duoc.pictomart.utils.Conexion;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MaterialRepository {
    private Connection conexLocal;

    public MaterialRepository() {
    }


    //crud:
    public boolean agregarCliente(Cliente c) throws SQLException {
        boolean resp = false;
        try {
            conexLocal = new Conexion().getCone();
            String sql = "INSERT INTO cliente (rut,nombre,apellido,correo,domicilio,fechaOrden) VALUES(?,?,?,?,?,?)";
            PreparedStatement ps = conexLocal.prepareStatement(sql);
            ps.setString(1, c.getRut());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getApellido());
            ps.setString(4, c.getCorreo());
            ps.setString(5, c.getDomicilio());
            ps.setDate(6, Date.valueOf(c.getFechaOrden()));

            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            conexLocal.close();
        }
        return resp;
    }


    public boolean agregarMaterial(Material m) throws SQLException {
        boolean resp = false;
        try {
            conexLocal = new Conexion().getCone();
            String sql = "INSERT INTO material(codigo,nombre,marca,calidad,precio,stock,estado,tipo,mina,es_acuarelable,ml,tipo_p) VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = conexLocal.prepareStatement(sql);
            ps.setString(1, m.getCodigo());
            ps.setString(2, m.getNombre());
            ps.setString(3, m.getMarca());
            ps.setString(4, m.getCalidad());
            ps.setDouble(5, m.getPrecio());
            ps.setInt(6, m.getStock());
            ps.setString(7, m.getEstado());
            if (m instanceof Lapiz l) {
                ps.setString(8, l.getMina());
                ps.setBoolean(9, l.isEsAcuarelable());
            } else if (m instanceof Pintura p) {
                ps.setInt(8, p.getMl());
                ps.setString(9, p.getTipoP());
            }
            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            ;
        } finally {
            conexLocal.close();
        }
        return resp;
    }

    public boolean modificarMaterial(Material m) {
        boolean resp = false;
        try {
            conexLocal = new Conexion().getCone();
            String sql = "UPDATE material SET nombre=?,marca=?,calidad=?,precio=?,stock=?,estado=?,tipo=?,mina=?,es_acuarelable=?,ml=?,tipo_p=? WHERE codigo=?";
            PreparedStatement ps = conexLocal.prepareStatement(sql);
            ps.setString(1,m.getNombre());
            ps.setString(2,m.getMarca());
            ps.setString(3,m.getCalidad());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}

