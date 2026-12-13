package cl.duoc.manacondos.controller;

import cl.duoc.manacondos.dao.PersistenciaException;
import cl.duoc.manacondos.dao.UnidadRepository;
import cl.duoc.manacondos.model.Propietario;
import cl.duoc.manacondos.model.Unidad;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TabPane;

public class MainController {

    @FXML private TabPane tabPane;
    @FXML private RegistroUnidadesController registroTabController;
    @FXML private ListadoGastosController listadoTabController;
    @FXML private GestionUbicablesController ubicablesTabController;

    private UnidadRepository repository;
    private ObservableList<Propietario> propietarios;
    private ObservableList<Unidad> unidades;

    public void initData(UnidadRepository repository,
                         ObservableList<Propietario> propietarios,
                         ObservableList<Unidad> unidades) {
        this.repository = repository;
        this.propietarios = propietarios;
        this.unidades = unidades;

        tabPane.getSelectionModel().selectedIndexProperty().addListener((obs, oldIdx, newIdx) -> {
            if (newIdx != null && newIdx.intValue() == 1 && listadoTabController != null) {
                listadoTabController.handleRefrescar();
            } else if (newIdx != null && newIdx.intValue() == 2 && ubicablesTabController != null) {
                ubicablesTabController.refrescarLista();
            }
        });
    }
}
