package cl.duoc.manacondos.dao;

import cl.duoc.manacondos.conexion.ConexionBD;
import cl.duoc.manacondos.model.Propietario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PropietarioDao {

    public void guardar(Propietario propietario)throws PersistenciaException{

        String sql = "INSERT INTO propietario (rut,nombre) VALUES (?,?)"
                +"ON DUPLICATE KEY UPDATE nombre=? ";


            try (Connection conn = ConexionBD.obtenerConexion();
                 PreparedStatement ps = conn.prepareStatement(sql)){
                ps.setString(1,propietario.getRut());
                ps.setString(2,propietario.getNombre());
                ps.setString(3,propietario.getNombre());
                ps.executeUpdate();

        }catch (SQLException e){
                throw new PersistenciaException("NO SE PUDO GUARDAR EL PROPIETARIO",e);
            }
    }
}
