package cl.duoc.manacondos.controller;

import cl.duoc.manacondos.dao.PersistenciaException;
import cl.duoc.manacondos.dao.UnidadRepository;
import cl.duoc.manacondos.model.Propietario;
import cl.duoc.manacondos.model.Unidad;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TabPane;

public class MainController {

    @FXML private TabPane tabPane;
    @FXML private RegistroUnidadesController registroTabController;
    @FXML private ListadoGastosController listadoTabController;
    @FXML private GestionUbicablesController ubicablesTabController;

    private UnidadRepository repository;
    private ObservableList<Unidad> unidades;

    public void initData(UnidadRepository repository)
    {
        this.repository = repository;
        this.unidades = FXCollections.observableArrayList();

        try
        {
            unidades.setAll(repository.ListarTodas());
        } catch (PersistenciaException e)
        {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText("No se pudieron cargar las unidades");
            alerta.setContentText(e.getMessage());
            alerta.show();
        }
        registroTabController.initContext(repository, unidades);
        listadoTabController.initContext(repository, unidades);
        ubicablesTabController.initContext(repository, unidades);

        tabPane.getSelectionModel().selectedIndexProperty().addListener((obs, anterior, nueva) ->
        {
            if (nueva.intValue() == 1 )
            {
                listadoTabController.handleRefrescar();
            }
            else if (nueva.intValue() == 2)
            {
                ubicablesTabController.refrescarLista();
            }
        });
    }
}
