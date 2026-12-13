package cl.duoc.manacondos.dao;

import cl.duoc.manacondos.conexion.ConexionBD;
import cl.duoc.manacondos.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class  UnidadDaoMysql implements UnidadDao {

    private static final int TIPO_DEPARTAMENTO =1 ;
    private static final int TIPO_ESTACIONAMIENTO= 2;
    private static final int TIPO_BODEGA= 3;

    @Override
    public void insertar(Unidad unidad) throws PersistenciaException {


        String sql = "INSERT INTO unidad(codigo,metros_cuadrados,rut_propietario,id_tipo,id_estado, "
                + "piso,dormitorios,techado,nivel,ventilacion) "
                + "VALUES(?,?,?,?,?,?,?,?,?,?)";

        try (Connection conn = ConexionBD.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, unidad.getCodigo());
            ps.setDouble(2,unidad.getMetrosCuadrados());
            ps.setString(3,unidad.getPropietario().getRut());
            ps.setInt(5,obtenerIdEstado(unidad.getEstado()));

            if(Departamento.TIPO.equals(unidad.getTipo())){

                Departamento dep = (Departamento)unidad;
                ps.setInt(4,TIPO_DEPARTAMENTO);
                ps.setInt(6,dep.getPiso());
                ps.setInt(7,dep.getDormitorios());
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9,Types.INTEGER);
                ps.setNull(10,Types.INTEGER);

            } else if (Estacionamiento.TIPO.equals(unidad.getTipo())) {

                Estacionamiento est = (Estacionamiento)unidad;
                ps.setInt(4,TIPO_ESTACIONAMIENTO);
                ps.setNull(6,Types.INTEGER);
                ps.setNull(7,Types.INTEGER);
                ps.setInt(8,est.isTechado()? 1:0);
                ps.setInt(9,est.getNivel());
                ps.setNull(10,Types.INTEGER);

            }
            else if (Bodega.TIPO.equals(unidad.getTipo())) {
                Bodega bod = (Bodega)unidad;
                ps.setInt(4,TIPO_BODEGA);
                ps.setNull(6,Types.INTEGER);
                ps.setNull(7,Types.INTEGER);
                ps.setNull(8,Types.INTEGER);
                ps.setInt(9,bod.getNivel());
                ps.setInt(10,bod.isVentilacion()?1:0 );


            } else {
                throw new SQLException("TIPO DE UNIDA DESCONOCIDA");
            }
                int filas = ps.executeUpdate();
                if(filas==0)
                    throw new PersistenciaException("NO SE PUDO REGISTRAR LA UNIDAD "+ unidad.getCodigo());


        }catch (SQLException e){
            throw new PersistenciaException("No se pudo registrar la Unidad",e);


        }


    }

    @Override
    public void actualizar(Unidad unidad) throws PersistenciaException {

        String sql="UPDATE unidad SET metros_cuadrados=?,rut_propietario=?,id_tipo=?,id_estado=?,"
                                + "piso=?,dormitorios=?,techado=?,nivel=?,ventilacion=? WHERE codigo=?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setDouble(1,unidad.getMetrosCuadrados());
            ps.setString(2,unidad.getPropietario().getRut());
            ps.setInt(4,obtenerIdEstado(unidad.getEstado()));
            ps.setString(10,unidad.getCodigo());
            if(Departamento.TIPO.equals(unidad.getTipo())){

                Departamento dep = (Departamento)unidad;
                ps.setInt(3,TIPO_DEPARTAMENTO);
                ps.setInt(5,dep.getPiso());
                ps.setInt(6,dep.getDormitorios());
                ps.setNull(7, Types.INTEGER);
                ps.setNull(8,Types.INTEGER);
                ps.setNull(9,Types.INTEGER);


            } else if (Estacionamiento.TIPO.equals(unidad.getTipo())) {

                Estacionamiento est = (Estacionamiento)unidad;
                ps.setInt(3,TIPO_ESTACIONAMIENTO);
                ps.setNull(5,Types.INTEGER);
                ps.setNull(6,Types.INTEGER);
                ps.setInt(7,est.isTechado()? 1:0);
                ps.setInt(8,est.getNivel());
                ps.setNull(9,Types.INTEGER);

            }
            else if (Bodega.TIPO.equals(unidad.getTipo())) {
                Bodega bod = (Bodega)unidad;
                ps.setInt(3,TIPO_BODEGA);
                ps.setNull(5,Types.INTEGER);
                ps.setNull(6,Types.INTEGER);
                ps.setNull(7,Types.INTEGER);
                ps.setInt(8,bod.getNivel());
                ps.setInt(9,bod.isVentilacion()?1:0 );


            } else {
                throw new SQLException("TIPO DE UNIDA DESCONOCIDA");
            }
            int filas = ps.executeUpdate();
            if(filas==0)
                throw new PersistenciaException("NO SE PUDO ACTUALIZAR LA UNIDAD "+ unidad.getCodigo());


        }catch (SQLException e){
            throw new PersistenciaException("No se pudo actualizar la Unidad",e);


        }


    }





    @Override
    public void eliminar(String codigo) throws PersistenciaException {

        String sql = "DELETE FROM unidad WHERE codigo=?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,codigo);

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("no se pudo eliminar la unidad");

            }

        }catch(SQLException e)
        {
            throw new PersistenciaException("no se puedo eliminar la Unidad ",e);


        }
    }



    @Override
    public List<Unidad> ListarTodas() throws PersistenciaException {

        String sql = "SELECT * FROM unidad ORDER BY codigo";

        List<Unidad>unidades = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String codigo = rs.getString("codigo");
                double metros_cuadrados = rs.getDouble("metros_cuadrados");
                String rut = rs.getString("rut_propietario");
                int idTipo = rs.getInt("id_tipo");
                String estado = obtenerNombreEstado(rs.getInt("id_estado"));

                Propietario propietario = new Propietario(rut, buscarNombrePropietario(conn, rut));

                Unidad unidad;
                if (idTipo == TIPO_DEPARTAMENTO) {

                    unidad = new Departamento(codigo, metros_cuadrados, propietario, estado,
                            rs.getInt("piso"), rs.getInt("dormitorios"));

                } else if (idTipo == TIPO_ESTACIONAMIENTO) {

                    unidad = new Estacionamiento(codigo, metros_cuadrados, propietario, estado,
                            rs.getBoolean("techado"), rs.getInt("nivel"));

                } else if (idTipo == TIPO_BODEGA) {

                    unidad = new Bodega(codigo, metros_cuadrados, propietario, estado,
                            rs.getInt("nivel"), rs.getBoolean("ventilacion"));


                } else {
                    throw new PersistenciaException("TIPO DE UNIDA DESCONOCIDA" + idTipo);
                }
                unidades.add(unidad);
            }

            }catch (SQLException e){
                throw new PersistenciaException("No se pudo cargar las Unidades",e);

            }
        return unidades;
    }

private int obtenerIdEstado (String estado){

        if (Unidad.PENDIENTE.equalsIgnoreCase(estado)){
            return 1;
        } else if (Unidad.PAGADO.equalsIgnoreCase(estado)) {
            return 2;

        }
        else {
            return 3;

        }
}
    private String obtenerNombreEstado (int idEstado){

        if (idEstado==1){
            return Unidad.PENDIENTE;
        } else if (idEstado==2) {
            return Unidad.PAGADO;

        }else{
            return Unidad.CONCILIADO;
        }


    }
    private String buscarNombrePropietario(Connection conn,String rut)
        throws SQLException{
        String sql= "SELECT nombre FROM propietario WHERE rut=?";
        try (PreparedStatement ps= conn.prepareStatement(sql)){
            ps.setString(1,rut);

            try (ResultSet rs = ps.executeQuery()){
                if (rs.next())
                {
                    return rs.getString("nombre");

                }
                    return"Sin nombre";

            }

        }
    }
}
