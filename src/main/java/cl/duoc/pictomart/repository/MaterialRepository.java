package cl.duoc.pictomart.repository;

import cl.duoc.pictomart.model.Cliente;
import cl.duoc.pictomart.model.Lapiz;
import cl.duoc.pictomart.model.Material;
import cl.duoc.pictomart.model.Pintura;
import cl.duoc.pictomart.utils.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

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
            ps.setString(2, c.getNombreC());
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
            String sql = "INSERT INTO material(codigo,nombre,marca,calidad,precio,stock,estado,tipo,mina,es_acuarelable,ml,tipo_p,fk_rut_cliente) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = conexLocal.prepareStatement(sql);
            ps.setString(1, m.getCodigo());
            ps.setString(2, m.getNombre());
            ps.setString(3, m.getMarca());
            ps.setString(4, m.getCalidad());
            ps.setDouble(5, m.getPrecio());
            ps.setInt(6, m.getStock());
            ps.setString(7, m.getEstado());
            ps.setString(8,m.getTipo());

            if (m instanceof Lapiz l) {
                //ps.setString(8,"LAPIZ");
                ps.setString(9, l.getMina());
                ps.setBoolean(10, l.isEsAcuarelable());
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12,Types.VARCHAR);
            } else if (m instanceof Pintura p) {
                //ps.setString(8,"PINTURA");
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10,Types.BOOLEAN );
                ps.setInt(11, p.getMl());
                ps.setString(12, p.getTipoP());
            }
            ps.setString(13,m.getCliente().getRut());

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

    public boolean modificarMaterial(Material m) throws SQLException {
        boolean resp = false;
        try {
            conexLocal = new Conexion().getCone();
            String sql = "UPDATE material SET nombre=?,marca=?,calidad=?,precio=?,stock=?,estado=?,tipo=?,mina=?,es_acuarelable=?,ml=?,tipo_p=?,fk_rut_cliente=? WHERE codigo=?";
            PreparedStatement ps = conexLocal.prepareStatement(sql);
            ps.setString(1,m.getNombre());
            ps.setString(2,m.getMarca());
            ps.setString(3,m.getCalidad());
            ps.setDouble(4,m.getPrecio());
            ps.setInt(5,m.getStock());
            ps.setString(6,m.getEstado());
            ps.setString(7,m.getTipo());
            if(m instanceof Pintura p){
                //ps.setString(7,"PINTURA");//tipo
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9,Types.BOOLEAN);
                ps.setInt(10,p.getMl());
                ps.setString(11,p.getTipoP());

            }else if (m instanceof Lapiz l){
                //ps.setString(7,"LAPIZ");//tipo
                ps.setString(8,l.getMina());
                ps.setBoolean(9,l.isEsAcuarelable());
                ps.setNull(10,Types.INTEGER);
                ps.setNull(11,Types.VARCHAR);
            }
            ps.setString(12,m.getCliente().getRut());
            ps.setString(13,m.getCodigo());
            int i = ps.executeUpdate();
            if(i==1){
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println( ex.getMessage() );
        }finally {
            conexLocal.close();
        }return resp;
    }
    public boolean eliminarMaterial(String codigo) throws SQLException {
        boolean resp = false;
        try{
            conexLocal=new Conexion().getCone();
            String sql= "DELETE FROM material WHERE codigo=?";
            PreparedStatement ps = conexLocal.prepareStatement(sql);
            ps.setString(1,codigo);
            int i = ps.executeUpdate();
            if(i==1){
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println( ex.getMessage() );
        }finally {
        conexLocal.close();
    }return resp;
    }

    public ArrayList<Cliente> obtenerClientes() throws SQLException {
        ArrayList<Cliente> clientes=new ArrayList<>();
        try {
            conexLocal=new Conexion().getCone();
            String sql="SELECT * FROM cliente";
            PreparedStatement ps =conexLocal.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while (rs.next()){
                Cliente c;
                String rut=rs.getString(1);
                String nombreC=rs.getString(2);
                String apellido=rs.getString(3);
                String correo=rs.getString(4);
                String domicilio=rs.getString(5);
                LocalDate fechaOrden= rs.getDate(6).toLocalDate();
                c= new Cliente(rut,nombreC,apellido,correo,domicilio,fechaOrden);
                clientes.add(c);


            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }finally {
            conexLocal.close();
        }return clientes;
    }

    public ArrayList<Material> obtenerMateriales() throws SQLException {
        ArrayList<Material> materiales = new ArrayList<>();
        try {
            conexLocal = new Conexion().getCone();
            String sql="SELECT m.*, c.RUT, c.NOMBRE_CLIENTE, c.APELLIDO, "
                    + "c.CORREO, c.DOMICILIO, c.fechaOrden "
                    + "FROM MATERIAL m "
                    + "INNER JOIN CLIENTE c ON m.FK_RUT_CLIENTE = c.RUT";
            PreparedStatement ps =conexLocal.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while (rs.next()){
                Material m;
                Cliente cliente=new Cliente(rs.getString("RUT"),
                        rs.getString("NOMBRE_CLIENTE"),rs.getString("APELLIDO"),rs.getString("CORREO"),rs.getString("DOMICILIO"),
                        rs.getDate("fechaOrden").toLocalDate());
                //cliente.setRut(rs.getString("FK_RUT_CLIENTE"));



                String codigo=rs.getString("CODIGO");
                String nombre=rs.getString("NOMBRE");
                String marca=rs.getString("MARCA");
                String calidad=rs.getString("CALIDAD");
                double precio=rs.getDouble("PRECIO");
                int stock=rs.getInt("STOCK");
                String estado= rs.getString("ESTADO");
                String tipo = rs.getString("TIPO");

                if(tipo.equals("LAPIZ")){
                    String mina=rs.getString("MINA");
                    boolean esAcuarelable=rs.getBoolean("ES_ACUARELABLE");
                    m=new Lapiz(codigo,nombre,marca,calidad,precio,stock,tipo,estado,cliente,mina,esAcuarelable);
                }else {
                    int ml=rs.getInt(11);
                    String tipoP=rs.getString(12);
                    m=new Pintura(codigo,nombre,marca,calidad,precio,stock,estado,tipo,cliente,ml,tipoP);

                }
                materiales.add(m);
            }

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }finally {
            conexLocal.close();
        }return materiales;
    }
    public Material obtenerMaterial(String codigo) throws SQLException {
        Material m=null;
        try {
            conexLocal=new Conexion().getCone();
            String sql="SELECT * FROM material WHERE codigo=?";
            PreparedStatement ps =conexLocal.prepareStatement(sql);
            ps.setString(1,codigo);
            ResultSet rs=ps.executeQuery();
            while (rs.next()){
                Cliente cliente=new Cliente();
                cliente.setRut(rs.getString("FK_RUT_CLIENTE"));

                String nombre=rs.getString(2);
                String marca=rs.getString(3);
                String calidad=rs.getString(4);
                double precio=rs.getDouble(5);
                int stock=rs.getInt(6);
                String estado= rs.getString(7);

                String tipo = rs.getString(8);
                if(tipo.equals("LAPIZ")){
                    String mina=rs.getString(9);
                    boolean esAcuarelable=rs.getBoolean(10);
                    m=new Lapiz(codigo,nombre,marca,calidad,precio,stock,estado,tipo,cliente,mina,esAcuarelable);
                }else {
                    int ml=rs.getInt(11);
                    String tipoP=rs.getString(12);
                    m=new Pintura(codigo,nombre,marca,calidad,precio,stock,estado,tipo,cliente,ml,tipoP);
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            }finally {
            conexLocal.close();
            }return m ;
    }
    public Material obtenersoloLapiz(String tipo) throws SQLException {
        Material m = null;
        try {
            conexLocal = new Conexion().getCone();
            String sql = "SELECT * FROM material WHERE tipo= ?";
            PreparedStatement ps = conexLocal.prepareStatement(sql);

            //ps.setString(8, tipo);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Cliente cliente=new Cliente();
                cliente.setRut(rs.getString("FK_RUT_CLIENTE"));

                String codigo = rs.getString(1);
                String nombre = rs.getString(2);
                String marca = rs.getString(3);
                String calidad = rs.getString(4);
                double precio = rs.getDouble(5);
                int stock = rs.getInt(6);
                String estado = rs.getString(7);


                //String tipo = rs.getString(8);
                if (tipo.equals("LAPIZ")) {
                    String mina = rs.getString(9);
                    boolean esAcuarelable = rs.getBoolean(10);
                    m = new Lapiz(codigo, nombre, marca, calidad, precio, stock, estado,tipo,cliente, mina, esAcuarelable);
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            conexLocal.close();
        }
        return m;
    }

    public ArrayList<Material> obtenerMaterialesLapices() throws SQLException {
        ArrayList<Material> materiales = new ArrayList<>();
        try {
            conexLocal = new Conexion().getCone();
            String sql="SELECT * FROM material";//RIGHT JOIN cliente ON material.FK_RUT_CLIENTE=cliente.RUT WHERE FK_RUT_CLIENTE=RUT
            PreparedStatement ps =conexLocal.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while (rs.next()){
                Material m;
                Cliente cliente=new Cliente();
                cliente.setRut(rs.getString("FK_RUT_CLIENTE"));

                String codigo=rs.getString(1);
                String nombre=rs.getString(2);
                String marca=rs.getString(3);
                String calidad=rs.getString(4);
                double precio=rs.getDouble(5);
                int stock=rs.getInt(6);
                String estado= rs.getString(7);

                String tipo = rs.getString(8);
                if(tipo.equals("LAPIZ")){
                    String mina=rs.getString(9);
                    boolean esAcuarelable=rs.getBoolean(10);
                    m=new Lapiz(codigo,nombre,marca,calidad,precio,stock,estado,tipo,cliente,mina,esAcuarelable);
                    materiales.add(m);
                }/*else {
                    int ml=rs.getInt(11);
                    String tipoP=rs.getString(12);
                    m=new Pintura(codigo,nombre,marca,calidad,precio,stock,estado,tipo,ml,tipoP);

                }*/

            }

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }finally {
            conexLocal.close();
        }return materiales;
    }
    public ArrayList<Material> obtenerMaterialesPinturas() throws SQLException {
        ArrayList<Material> materiales = new ArrayList<>();
        try {
            conexLocal = new Conexion().getCone();
            String sql="SELECT * FROM material";//RIGHT JOIN cliente ON material.FK_RUT_CLIENTE=cliente.RUT WHERE FK_RUT_CLIENTE=RUT
            PreparedStatement ps =conexLocal.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while (rs.next()){
                Material m;
                Cliente cliente=new Cliente();
                cliente.setRut(rs.getString("FK_RUT_CLIENTE"));

                String codigo=rs.getString(1);
                String nombre=rs.getString(2);
                String marca=rs.getString(3);
                String calidad=rs.getString(4);
                double precio=rs.getDouble(5);
                int stock=rs.getInt(6);
                String estado= rs.getString(7);

                String tipo = rs.getString(8);
                if(tipo.equals("PINTURA")){
                    int ml=rs.getInt(11);
                    String tipoP=rs.getString(12);
                    m=new Pintura(codigo,nombre,marca,calidad,precio,stock,estado,tipo,cliente,ml,tipoP);
                    materiales.add(m);
                }/*else {
                    String mina=rs.getString(9);
                    boolean esAcuarelable=rs.getBoolean(10);
                    m=new Lapiz(codigo,nombre,marca,calidad,precio,stock,estado,tipo,mina,esAcuarelable);
                }*/

            }

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }finally {
            conexLocal.close();
        }return materiales;
    }

    }

