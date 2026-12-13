package cl.duoc.manacondos.controller;

import cl.duoc.manacondos.model.*;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;

public class RegistroUnidadesController {

    @FXML private TextField txtRut;
    @FXML private TextField txtNombreProp;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private ComboBox<Propietario> cmbPropietario;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtMetros;
    @FXML private ComboBox<String> cmbEstado;

    @FXML private HBox boxDepartamento;
    @FXML private TextField txtPiso;
    @FXML private TextField txtDormitorios;

    @FXML private HBox boxBodega;
    @FXML private TextField txtNivelBodega;
    @FXML private CheckBox chkVentilacion;

    @FXML private HBox boxEstacionamiento;
    @FXML private TextField txtNivelEstacionamiento;
    @FXML private CheckBox chkTechado;

    @FXML private Label lblMensaje;

    private ObservableList<Propietario> propietarios;
    private ObservableList<Unidad> unidades;
    private Runnable onDataMutated;

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll(Departamento.TIPO, Bodega.TIPO, Estacionamiento.TIPO);
        cmbTipo.setValue(Departamento.TIPO);

        cmbEstado.getItems().addAll(Unidad.PENDIENTE, Unidad.PAGADO, Unidad.CONCILIADO);
        cmbEstado.setValue(Unidad.PENDIENTE);

        cmbPropietario.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Propietario item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getRut() + " - " + item.getNombre());
            }
        });
        cmbPropietario.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Propietario item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "Seleccione propietario" : item.getRut() + " - " + item.getNombre());
            }
        });

        actualizarCamposTipo();
    }

    public void initContext(ObservableList<Propietario> propietarios,
                            ObservableList<Unidad> unidades,
                            Runnable onDataMutated) {
        this.propietarios = propietarios;
        this.unidades = unidades;
        this.onDataMutated = onDataMutated;
        cmbPropietario.setItems(propietarios);
        if (!propietarios.isEmpty() && cmbPropietario.getValue() == null) {
            cmbPropietario.setValue(propietarios.get(0));
        }
    }

    @FXML
    private void handleCambioTipo() {
        actualizarCamposTipo();
    }

    private void actualizarCamposTipo() {
        String tipo = cmbTipo.getValue();
        boolean esDepto = Departamento.TIPO.equals(tipo);
        boolean esBodega = Bodega.TIPO.equals(tipo);
        boolean esEstac = Estacionamiento.TIPO.equals(tipo);

        setVisibleManaged(boxDepartamento, esDepto);
        setVisibleManaged(boxBodega, esBodega);
        setVisibleManaged(boxEstacionamiento, esEstac);

        if (esDepto) {
            txtCodigo.setPromptText("Ej: DEP-101");
        } else if (esBodega) {
            txtCodigo.setPromptText("Ej: BOD-001");
        } else if (esEstac) {
            txtCodigo.setPromptText("Ej: EST-001");
        }
    }

    private void setVisibleManaged(HBox box, boolean visible) {
        box.setVisible(visible);
        box.setManaged(visible);
    }

    @FXML
    private void handleAgregarPropietario() {
        try {
            Propietario nuevo = new Propietario(txtRut.getText(), txtNombreProp.getText());
            boolean existe = propietarios.stream().anyMatch(p -> p.getRut().equals(nuevo.getRut()));
            if (existe) {
                throw new IllegalArgumentException("Ya existe un propietario registrado con el RUT " + nuevo.getRut());
            }
            propietarios.add(nuevo);
            cmbPropietario.setValue(nuevo);
            txtRut.clear();
            txtNombreProp.clear();
            notificarCambio("Propietario agregado y guardado: " + nuevo.getRut() + " - " + nuevo.getNombre());
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    @FXML
    private void handleRegistrarUnidad() {
        try {
            Propietario prop = cmbPropietario.getValue();
            if (prop == null) {
                throw new IllegalArgumentException("Debe seleccionar un propietario.");
            }
            double metros = Double.parseDouble(txtMetros.getText().trim());
            String codigo = txtCodigo.getText().trim();
            String estado = cmbEstado.getValue();
            String tipo = cmbTipo.getValue();

            Unidad creada;
            if (Departamento.TIPO.equals(tipo)) {
                int piso = Integer.parseInt(txtPiso.getText().trim());
                int dormitorios = Integer.parseInt(txtDormitorios.getText().trim());
                creada = new Departamento(codigo, metros, prop, estado, piso, dormitorios);
            } else if (Bodega.TIPO.equals(tipo)) {
                int nivel = Integer.parseInt(txtNivelBodega.getText().trim());
                creada = new Bodega(codigo, metros, prop, estado, nivel, chkVentilacion.isSelected());
            } else {
                int nivel = Integer.parseInt(txtNivelEstacionamiento.getText().trim());
                creada = new Estacionamiento(codigo, metros, prop, estado, chkTechado.isSelected(), nivel);
            }

            boolean codigoDuplicado = unidades.stream()
                    .anyMatch(u -> u.getCodigo().equalsIgnoreCase(creada.getCodigo()));
            if (codigoDuplicado) {
                throw new IllegalArgumentException("Ya existe una unidad registrada con el código " + creada.getCodigo());
            }

            unidades.add(creada);
            limpiarFormularioUnidad();
            notificarCambio("Unidad registrada y guardada: " + creada.getCodigo() + " (" + creada.getTipo() + ")");
        } catch (NumberFormatException ex) {
            mostrarError("Ingrese valores numéricos válidos en metros, piso, dormitorios o nivel.");
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void notificarCambio(String mensajeExito) {
        if (onDataMutated != null) {
            onDataMutated.run();
        }
        lblMensaje.setStyle("-fx-text-fill: green;");
        lblMensaje.setText(mensajeExito);
    }

    private void limpiarFormularioUnidad() {
        txtCodigo.clear();
        txtMetros.clear();
        txtPiso.clear();
        txtDormitorios.clear();
        txtNivelBodega.clear();
        txtNivelEstacionamiento.clear();
        chkVentilacion.setSelected(false);
        chkTechado.setSelected(false);
    }

    private void mostrarError(String msg) {
        lblMensaje.setStyle("-fx-text-fill: #c0392b;");
        lblMensaje.setText(msg);
    }
}
