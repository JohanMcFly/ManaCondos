package cl.duoc.manacondos.dao;

import cl.duoc.manacondos.model.Unidad;

import java.util.List;

public interface UnidadDao  {
    void insertar(Unidad unidad) throws PersistenciaException;
    void actualizar(Unidad unidad) throws PersistenciaException;
    void eliminar(String codigo) throws PersistenciaException;

    List <Unidad> ListarTodas() throws PersistenciaException;



}
