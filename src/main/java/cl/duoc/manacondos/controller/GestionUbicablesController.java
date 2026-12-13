package cl.duoc.manacondos.controller;

import cl.duoc.manacondos.dao.PersistenciaException;
import cl.duoc.manacondos.dao.UnidadRepository;
import cl.duoc.manacondos.model.Ubicable;
import cl.duoc.manacondos.model.Unidad;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class GestionUbicablesController {

    @FXML private ListView<Unidad> listaUnidades;
    @FXML private ComboBox<String> cmbNuevoEstado;
    @FXML private Button btnCambiarEstado;
    @FXML private TextField txtNuevoNivel;
    @FXML private Button btnCambiarNivel;
    @FXML private Label lblEstado;

    private ObservableList<Unidad> unidades;
    private UnidadRepository repository;

    @FXML
    public void initialize() {
        cmbNuevoEstado.getItems().addAll(Unidad.PENDIENTE, Unidad.PAGADO, Unidad.CONCILIADO);
        cmbNuevoEstado.setValue(Unidad.PAGADO);

        listaUnidades.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Unidad u, boolean empty) {
                super.updateItem(u, empty);
                if (empty || u == null) {
                    setText(null);
                } else {
                    String nivelTxt = (u instanceof Ubicable ub) ? " | Nivel: " + ub.getNivel() : "";
                    setText(u.getCodigo() + " - " + u.getTipo()
                            + " | Estado: " + u.getEstado()
                            + nivelTxt
                            + " | Prop: " + u.getPropietario().getNombre());
                }
            }
        });

        listaUnidades.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, seleccionada) -> {
            if (seleccionada == null) {
                txtNuevoNivel.clear();
                txtNuevoNivel.setDisable(true);
                btnCambiarNivel.setDisable(true);
                return;
            }
            cmbNuevoEstado.setValue(seleccionada.getEstado());
            if (seleccionada instanceof Ubicable ub) {
                txtNuevoNivel.setDisable(false);
                btnCambiarNivel.setDisable(false);
                txtNuevoNivel.setText(String.valueOf(ub.getNivel()));
            } else {
                txtNuevoNivel.clear();
                txtNuevoNivel.setDisable(true);
                btnCambiarNivel.setDisable(true);
            }
        });
    }

    public void initContext(UnidadRepository repository, ObservableList<Unidad> unidades) {

        this.repository = repository;
        this.unidades = unidades;
        this.listaUnidades.setItems(unidades);
    }

    public void refrescarLista() {
        if (listaUnidades != null) {
            listaUnidades.refresh();
        }
    }

    @FXML
    private void handleActualizarEstado() {
        Unidad sel = listaUnidades.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarError("Seleccione una unidad de la lista.");
            return;
        }
        try {
            sel.setEstado(cmbNuevoEstado.getValue());
            repository.actualizar(sel);
            listaUnidades.refresh();
            lblEstado.setStyle("-fx-text-fill: green;");
            lblEstado.setText("Estado actualizado y guardado ('" + sel.getEstado() + "') para " + sel.getCodigo() + ".");
        }
        catch (PersistenciaException ex) {
            mostrarError("Error al guardar en la base de datos: " + ex.getMessage());}

        catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    @FXML
    private void handleActualizarNivel() {
        Unidad sel = listaUnidades.getSelectionModel().getSelectedItem();
        if (!(sel instanceof Ubicable ub)) {
            mostrarError("La unidad seleccionada no implementa Ubicable.");
            return;
        }
        try {
            int nuevoNivel = Integer.parseInt(txtNuevoNivel.getText().trim());
            ub.setNivel(nuevoNivel);
            repository.actualizar(sel);
            listaUnidades.refresh();
            lblEstado.setStyle("-fx-text-fill: green;");
            lblEstado.setText("Nivel actualizado y guardado (" + ub.getNivel() + ") para " + sel.getCodigo() + ".");
        } catch (NumberFormatException ex) {
            mostrarError("El nivel debe ser un número entero.");
        } catch (PersistenciaException ex){
            mostrarError("Error al guardar en la base de datos: " + ex.getMessage());
        }
        catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void mostrarError(String msg) {
        lblEstado.setStyle("-fx-text-fill: #c0392b;");
        lblEstado.setText(msg);
    }
}
