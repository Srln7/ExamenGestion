/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;
import conexion.Conexion;
import modelo.Cliente;

public class ClienteDAO {

    public void insertar(Cliente c) {
        String sql = "INSERT INTO cliente(nombre, nit, dpi, telefono, correo, tipo_cliente, fecha_registro, id_sucursal) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getNit());
            ps.setString(3, c.getDpi());
            ps.setString(4, c.getTelefono());
            ps.setString(5, c.getCorreo());
            ps.setString(6, c.getTipoCliente());
            ps.setString(7, c.getFechaRegistro());
            ps.setString(8, c.getIdSucursal());

            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public Cliente buscar(int id) {
        String sql = "SELECT * FROM cliente WHERE id_cliente=?";
        Cliente c = null;

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                c = new Cliente();
                c.setId(rs.getInt("id_cliente"));
                c.setNombre(rs.getString("nombre"));
                c.setNit(rs.getString("nit"));
                c.setDpi(rs.getString("dpi"));
                c.setTelefono(rs.getString("telefono"));
                c.setCorreo(rs.getString("correo"));
                c.setTipoCliente(rs.getString("tipo_cliente"));
                c.setFechaRegistro(rs.getString("fecha_registro"));
                c.setIdSucursal(rs.getString("id_sucursal"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return c;
    }

    public void actualizar(Cliente c) {
        String sql = "UPDATE cliente SET nombre=?, nit=?, dpi=?, telefono=?, correo=?, tipo_cliente=?, fecha_registro=?, id_sucursal=? WHERE id_cliente=?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getNit());
            ps.setString(3, c.getDpi());
            ps.setString(4, c.getTelefono());
            ps.setString(5, c.getCorreo());
            ps.setString(6, c.getTipoCliente());
            ps.setString(7, c.getFechaRegistro());
            ps.setString(8, c.getIdSucursal());
            ps.setInt(9, c.getId());

            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM cliente WHERE id_cliente=?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}