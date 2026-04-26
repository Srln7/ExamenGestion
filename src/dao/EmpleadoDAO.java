/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.*;
import conexion.Conexion;
import modelo.Empleado;

public class EmpleadoDAO {

    public void insertar(Empleado e) {
        String sql = "INSERT INTO empleado(nombre, dpi, puesto, salario, fecha_contratacion, id_sucursal) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getNombre());
            ps.setString(2, e.getDpi());
            ps.setString(3, e.getPuesto());
            ps.setDouble(4, e.getSalario());
            ps.setString(5, e.getFechaContratacion());
            ps.setInt(6, e.getIdSucursal());

            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public Empleado buscar(int id) {
        String sql = "SELECT * FROM empleado WHERE id_empleado=?";
        Empleado e = null;

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                e = new Empleado();
                e.setId(rs.getInt("id_empleado"));
                e.setNombre(rs.getString("nombre"));
                e.setDpi(rs.getString("dpi"));
                e.setPuesto(rs.getString("puesto"));
                e.setSalario(rs.getDouble("salario"));
                e.setFechaContratacion(rs.getString("fecha_contratacion"));
                e.setIdSucursal(rs.getInt("id_sucursal"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return e;
    }

    public void actualizar(Empleado e) {
        String sql = "UPDATE empleado SET nombre=?, dpi=?, puesto=?, salario=?, fecha_contratacion=?, id_sucursal=? WHERE id_empleado=?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getNombre());
            ps.setString(2, e.getDpi());
            ps.setString(3, e.getPuesto());
            ps.setDouble(4, e.getSalario());
            ps.setString(5, e.getFechaContratacion());
            ps.setInt(6, e.getIdSucursal());
            ps.setInt(7, e.getId());

            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM empleado WHERE id_empleado=?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}