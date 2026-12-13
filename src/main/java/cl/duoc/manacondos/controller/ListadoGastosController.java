package cl.duoc.manacondos.controller;

import cl.duoc.manacondos.dao.PersistenciaException;
import cl.duoc.manacondos.dao.UnidadRepository;
import cl.duoc.manacondos.model.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.Optional;

public class ListadoGastosController {

    @FXML private ComboBox<String> cmbFiltroTipo;
    @FXML private ComboBox<String> cmbFiltroEstado;
    @FXML private TextField txtBuscar;
    @FXML private TableView<Unidad> tabla;
    @FXML private TableColumn<Unidad, String> colCodigo;
    @FXML private TableColumn<Unidad, String> colTipo;
    @FXML private TableColumn<Unidad, String> colProp;
    @FXML private TableColumn<Unidad, String> colMetros;
    @FXML private TableColumn<Unidad, String> colDetalle;
    @FXML private TableColumn<Unidad, String> colEstado;
    @FXML private TableColumn<Unidad, String> colGasto;
    @FXML private Label lblTotal;

    private UnidadRepository repository;
    private ObservableList<Unidad> unidades;
    private FilteredList<Unidad> filtradas;

    @FXML
    public void initialize() {
        cmbFiltroTipo.getItems().addAll("Todos", Departamento.TIPO, Bodega.TIPO, Estacionamiento.TIPO);
        cmbFiltroTipo.setValue("Todos");

        cmbFiltroEstado.getItems().addAll("Todos", Unidad.PENDIENTE, Unidad.PAGADO, Unidad.CONCILIADO);
        cmbFiltroEstado.setValue("Todos");

        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colProp.setCellValueFactory(c -> {
            Propietario p = c.getValue().getPropietario();
            return new SimpleStringProperty(p.getNombre() + " (" + p.getRut() + ")");
        });
        colMetros.setCellValueFactory(c -> new SimpleStringProperty(
                String.format("%.1f", c.getValue().getMetrosCuadrados())));
        colDetalle.setCellValueFactory(c -> new SimpleStringProperty(formatearDetalle(c.getValue())));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colGasto.setCellValueFactory(c -> new SimpleStringProperty(
                String.format("$%,.0f", c.getValue().calcularGastoComun())));
        txtBuscar.textProperty().addListener((obs, anterior, nuevo) ->
        {
            aplicarFiltros();
            actualizarTotal();
        });
    }

    public void initContext(UnidadRepository repository, ObservableList<Unidad> unidades) {
        this.repository = repository;
        this.unidades = unidades;
        this.filtradas = new FilteredList<>(unidades, u -> true);
        this.tabla.setItems(filtradas);

        this.unidades.addListener((ListChangeListener<Unidad>) change -> {
            aplicarFiltros();
            tabla.refresh();
            actualizarTotal();
        });

        aplicarFiltros();
        actualizarTotal();
    }

    @FXML
    private void handleFiltrar() {
        aplicarFiltros();
        actualizarTotal();
    }

    @FXML
    void handleRefrescar() {
        if (tabla != null) {
            tabla.refresh();
        }
        actualizarTotal();
    }

    @FXML
    private void handleEliminar()
    {
        Unidad seleccionada = tabla.getSelectionModel().getSelectedItem();
        if (seleccionada == null)
        {
            Alert aviso = new Alert(Alert.AlertType.WARNING);
            aviso.setHeaderText("Seleccione una unidad de la tabla");
            aviso.show();
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setHeaderText("¿Eliminar la unidad " + seleccionada.getCodigo() + "?");
        confirmacion.setContentText("Esta acción no se puede deshacer.");
        Optional<ButtonType> respuesta = confirmacion.showAndWait();

        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK)
        {
            try
            {
                repository.eliminar(seleccionada.getCodigo());
                unidades.remove(seleccionada);
            }
            catch (PersistenciaException e)
            {
                Alert error = new Alert(Alert.AlertType.ERROR);
                error.setHeaderText("No se pudo eliminar la unidad");
                error.setContentText(e.getMessage());
                error.show();
            }
        }
    }



    private void aplicarFiltros() {
        if (filtradas == null) {
            return;
        }
        String tipoSel = cmbFiltroTipo.getValue();
        String estadoSel = cmbFiltroEstado.getValue();
        String texto = txtBuscar.getText().trim().toLowerCase();

        filtradas.setPredicate(u -> {
            boolean coincideTipo = tipoSel == null || "Todos".equals(tipoSel)
                    || u.getTipo().equalsIgnoreCase(tipoSel);
            boolean coincideEstado = estadoSel == null || "Todos".equals(estadoSel)
                    || u.getEstado().equalsIgnoreCase(estadoSel);
            boolean coincideTexto = texto.isEmpty()
                    || u.getCodigo().toLowerCase().contains(texto)
                    || u.getPropietario().getRut().toLowerCase().contains(texto)
                    || u.getPropietario().getNombre().toLowerCase().contains(texto);
            return coincideTipo && coincideEstado && coincideTexto;
        });
    }

    private void actualizarTotal() {
        if (filtradas == null) {
            lblTotal.setText("Total gastos comunes filtrados (0 unidades): $0");
            return;
        }
        double suma = filtradas.stream().mapToDouble(Unidad::calcularGastoComun).sum();
        lblTotal.setText(String.format("Total gastos comunes filtrados (%d unidades): $%,.0f",
                filtradas.size(), suma));
    }

    private String formatearDetalle(Unidad u) {
        if (u instanceof Departamento d) {
            return "Piso " + d.getPiso() + " · " + d.getDormitorios() + " dorm.";
        }
        if (u instanceof Bodega b) {
            return "Nivel " + b.getNivel() + " · " + (b.isVentilacion() ? "Ventilada" : "Sin ventilación");
        }
        if (u instanceof Estacionamiento e) {
            return "Nivel " + e.getNivel() + " · " + (e.isTechado() ? "Techado" : "Descubierto");
        }
        return "";
    }
}
