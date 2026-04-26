/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.*;
import conexion.Conexion;
import modelo.Sucursal;

public class SucursalDAO {

    public void insertar(Sucursal s) {
        String sql = "INSERT INTO sucursal(nombre, direccion, telefono, ciudad) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getNombre());
            ps.setString(2, s.getDireccion());
            ps.setString(3, s.getTelefono());
            ps.setString(4, s.getCiudad());

            ps.executeUpdate();
            System.out.println("Insertado");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Sucursal buscar(int id) {
        String sql = "SELECT * FROM sucursal WHERE id_sucursal = ?";
        Sucursal s = null;

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s = new Sucursal();
                s.setId(rs.getInt("id_sucursal"));
                s.setNombre(rs.getString("nombre"));
                s.setDireccion(rs.getString("direccion"));
                s.setTelefono(rs.getString("telefono"));
                s.setCiudad(rs.getString("ciudad"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return s;
    }

    public void actualizar(Sucursal s) {
        String sql = "UPDATE sucursal SET nombre=?, direccion=?, telefono=?, ciudad=? WHERE id_sucursal=?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getNombre());
            ps.setString(2, s.getDireccion());
            ps.setString(3, s.getTelefono());
            ps.setString(4, s.getCiudad());
            ps.setInt(5, s.getId());

            ps.executeUpdate();
            System.out.println("Actualizado");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM sucursal WHERE id_sucursal = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Eliminado");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}