package cl.duoc.manacondos.dao;

import cl.duoc.manacondos.conexion.ConexionBD;
import cl.duoc.manacondos.model.Departamento;
import cl.duoc.manacondos.model.Unidad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class  UnidadDaoMysql implements UnidadDao {

    @Override
    public void insertar(Unidad unidad) throws PersistenciaException {


        String sql = "INSERT INTO unidad(codigo,metros_cuadrados,rut_propietario,id_tipo,id_estado"
                + "piso,dormitorios,techado,nivel,ventilacion"
                + "VALUES(?,?,?,?,?,?,?,?,?,?)";

        try (Connection conn = ConexionBD.obtenerConexion();
            PreparedStatement ps = conn.preparedStatement(sql)){
            ps.setString(1, unidad.getCodigo());
            ps.setDouble(2,unidad.getMetrosCuadrados());
            ps.setString(3,unidad.getPropietario().getRut());
            ps.setInt(5,obtenerIdEstado(unidad.getEstado()));

            if(Departamento.TIPO.equals(unidad.getTipo())){

                Departamento dep = (Departamento)unidad;
                ps.setInt(4,TIPO);
            }

            ps.setNull();


        }catch (SQLException e){
            throw new PersistenciaException("No se pudo registrar la Unidad");


        }




        Connection conn =  null;

    }

    @Override
    public void actualizar(Unidad unidad) throws PersistenciaException {

    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {

    }

    @Override
    public List<Unidad> ListarTodas() throws PersistenciaException {
        return List.of();
    }


}
