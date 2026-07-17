package gtid232oecg;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.sql.*;
import java.time.LocalDate;

public class PrimaryController {
    @FXML private TextField txtCodigo, txtCostoMantenimiento;
    @FXML private DatePicker dpFechaInicio, dpFechaEntrega;
    @FXML private TableView<Mantenimiento> tblInventario;
    @FXML private TableColumn<Mantenimiento, String> colCodigo;
    @FXML private TableColumn<Mantenimiento, LocalDate> colFechaInicio, colFechaEntrega;
    @FXML private TableColumn<Mantenimiento, Double> colCosto;

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colFechaInicio.setCellValueFactory(new PropertyValueFactory<>("fechaInicio"));
        colFechaEntrega.setCellValueFactory(new PropertyValueFactory<>("fechaEntrega"));
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costo"));
        cargarTabla();
    }

    public void cargarTabla() {
        ObservableList<Mantenimiento> lista = FXCollections.observableArrayList();
        String sql = "SELECT * FROM mantenimiento";
        try (Connection conn = ConexionBD.conectar(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Mantenimiento(
                    rs.getString("codigo"), 
                    rs.getDate("fecha_inicio").toLocalDate(), 
                    rs.getDate("fecha_entrega").toLocalDate(), 
                    rs.getDouble("costo")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        tblInventario.setItems(lista);
    }

    @FXML
    public void agregar() {
        String sql = "INSERT INTO mantenimiento (codigo, fecha_inicio, fecha_entrega, costo) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, txtCodigo.getText());
            ps.setDate(2, Date.valueOf(dpFechaInicio.getValue()));
            ps.setDate(3, Date.valueOf(dpFechaEntrega.getValue()));
            ps.setDouble(4, Double.parseDouble(txtCostoMantenimiento.getText()));
            ps.executeUpdate();
            cargarTabla();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    public void modificar() {
        String sql = "UPDATE mantenimiento SET fecha_inicio=?, fecha_entrega=?, costo=? WHERE codigo=?";
        try (Connection conn = ConexionBD.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(dpFechaInicio.getValue()));
            ps.setDate(2, Date.valueOf(dpFechaEntrega.getValue()));
            ps.setDouble(3, Double.parseDouble(txtCostoMantenimiento.getText()));
            ps.setString(4, txtCodigo.getText());
            ps.executeUpdate();
            cargarTabla();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    public void darDeBaja() {
        String sql = "DELETE FROM mantenimiento WHERE codigo=?";
        try (Connection conn = ConexionBD.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, txtCodigo.getText());
            ps.executeUpdate();
            cargarTabla();
        } catch (Exception e) { e.printStackTrace(); }
    }
}