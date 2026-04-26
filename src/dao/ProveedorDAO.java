/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.*;
import conexion.Conexion;
import modelo.Proveedor;

public class ProveedorDAO {

    public void insertar(Proveedor p) {
        String sql = "INSERT INTO proveedor(nombre_empresa, nit, contacto, telefono, producto_principal, fecha_contrato, id_sucursal) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNombreEmpresa());
            ps.setString(2, p.getNit());
            ps.setString(3, p.getContacto());
            ps.setString(4, p.getTelefono());
            ps.setString(5, p.getProductoPrincipal());
            ps.setString(6, p.getFechaContrato());
            ps.setInt(7, p.getIdSucursal());

            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public Proveedor buscar(int id) {
        String sql = "SELECT * FROM proveedor WHERE id_proveedor=?";
        Proveedor p = null;

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Proveedor();
                p.setId(rs.getInt("id_proveedor"));
                p.setNombreEmpresa(rs.getString("nombre_empresa"));
                p.setNit(rs.getString("nit"));
                p.setContacto(rs.getString("contacto"));
                p.setTelefono(rs.getString("telefono"));
                p.setProductoPrincipal(rs.getString("producto_principal"));
                p.setFechaContrato(rs.getString("fecha_contrato"));
                p.setIdSucursal(rs.getInt("id_sucursal"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return p;
    }

    public void actualizar(Proveedor p) {
        String sql = "UPDATE proveedor SET nombre_empresa=?, nit=?, contacto=?, telefono=?, producto_principal=?, fecha_contrato=?, id_sucursal=? WHERE id_proveedor=?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNombreEmpresa());
            ps.setString(2, p.getNit());
            ps.setString(3, p.getContacto());
            ps.setString(4, p.getTelefono());
            ps.setString(5, p.getProductoPrincipal());
            ps.setString(6, p.getFechaContrato());
            ps.setInt(7, p.getIdSucursal());
            ps.setInt(8, p.getId());

            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM proveedor WHERE id_proveedor=?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}