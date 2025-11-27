package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;

import connection.Conexion;
import model.Cliente;

public class ClienteDAO {
    public boolean insertar(Cliente c) {
        String sql = "INSERT INTO clientes (nombre, documento, correo, telefono, tipo) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, c.getNombre());
            pst.setString(2, c.getDocumento());
            pst.setString(3, c.getCorreo());
            pst.setString(4, c.getTelefono());
            pst.setString(5, c.getTipo());

            pst.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error al insertar a la tabla: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Cliente c) {
        String sql = "UPDATE clientes SET nombre=?, documento=?, correo=?, telefono=?, tipo=? WHERE id_clientes=?";

        try (Connection con = Conexion.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, c.getNombre());
            pst.setString(2, c.getDocumento());
            pst.setString(3, c.getCorreo());
            pst.setString(4, c.getTelefono());
            pst.setString(5, c.getTipo());
            pst.setInt(6, c.getId_cliente());

            pst.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM clientes WHERE id_clientes=?";

        try (Connection con = Conexion.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Cliente> listar() {
        ArrayList<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes";

        try (Connection con = Conexion.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setId_cliente(rs.getInt("id_clientes"));
                c.setNombre(rs.getString("nombre"));
                c.setDocumento(rs.getString("documento"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
                c.setTipo(rs.getString("tipo"));

                lista.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }

        return lista;
    }
}
