package cl.duoc.manacondos.dao;

import cl.duoc.manacondos.model.Unidad;

import java.util.List;

public class UnidadRepository {

    private final UnidadDao unidadDao;
    private final PropietarioDao propietarioDao;

    public UnidadRepository(){

        this.unidadDao=new UnidadDaoMysql();
        this.propietarioDao = new PropietarioDao();
    }
    public List<Unidad> ListarTodas() throws PersistenciaException {
        return unidadDao.ListarTodas();
    }
    public void insertar(Unidad unidad) throws PersistenciaException {
        propietarioDao.guardar(unidad.getPropietario());
        unidadDao.insertar(unidad);
    }
    public void actualizar(Unidad unidad) throws PersistenciaException {

        propietarioDao.guardar(unidad.getPropietario());
        unidadDao.actualizar(unidad);
    }
    public void eliminar(String codigo) throws PersistenciaException {

        unidadDao.eliminar(codigo);
    }
}

