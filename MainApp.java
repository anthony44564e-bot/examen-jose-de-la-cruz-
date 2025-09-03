package com.zxrentcar;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.time.LocalDate;

public class MainApp extends Application {

    private TextField txtNombre = new TextField();
    private TextField txtEdad = new TextField();
    private TextField txtCedula = new TextField();
    private TextField txtTarjeta = new TextField();
    private TextField txtVehiculo = new TextField();
    private DatePicker dpInicio = new DatePicker();
    private DatePicker dpFin = new DatePicker();

    private TableView<Cliente> tableView = new TableView<>();
    private ObservableList<Cliente> clientes = FXCollections.observableArrayList();

    private Connection conectar() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/zxRentCar",
            "root",
            "tu_password"
        );
    }

    @Override
    public void start(Stage stage) {
        txtNombre.setPromptText("Nombre");
        txtEdad.setPromptText("Edad");
        txtCedula.setPromptText("Cédula");
        txtTarjeta.setPromptText("Tarjeta de crédito");
        txtVehiculo.setPromptText("Vehículo");

        Button btnGuardar = new Button("GUARDAR");
        Button btnLimpiar = new Button("LIMPIAR");

        btnGuardar.setOnAction(e -> guardarCliente());
        btnLimpiar.setOnAction(e -> limpiarCampos());

        tableView.setItems(clientes);

        VBox root = new VBox(10,
                txtNombre, txtEdad, txtCedula, txtTarjeta,
                txtVehiculo, dpInicio, dpFin,
                btnGuardar, btnLimpiar, tableView);

        stage.setScene(new Scene(root, 400, 600));
        stage.setTitle("zxRentCar - Registro de Alquiler");
        stage.show();
    }

    private void guardarCliente() {
        try {
            int edad = Integer.parseInt(txtEdad.getText());

            if (edad < 18) {
                mostrarAlerta("El cliente debe ser mayor de 18 años");
                return;
            }

            if (txtTarjeta.getText().isEmpty()) {
                mostrarAlerta("Debe ingresar una tarjeta de crédito");
                return;
            }

            Cliente cliente = new Cliente(
                    txtNombre.getText(),
                    edad,
                    txtCedula.getText(),
                    txtTarjeta.getText(),
                    txtVehiculo.getText(),
                    dpInicio.getValue(),
                    dpFin.getValue()
            );

            try (Connection con = conectar()) {
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO cliente(nombre, edad, cedula, tarjeta_credito, vehiculo, fecha_inicio, fecha_fin) VALUES (?, ?, ?, ?, ?, ?, ?)"
                );
                ps.setString(1, cliente.getNombre());
                ps.setInt(2, cliente.getEdad());
                ps.setString(3, cliente.getCedula());
                ps.setString(4, cliente.getTarjeta());
                ps.setString(5, cliente.getVehiculo());
                ps.setDate(6, Date.valueOf(cliente.getFechaInicio()));
                ps.setDate(7, Date.valueOf(cliente.getFechaFin()));
                ps.executeUpdate();
            }

            clientes.add(cliente);
            mostrarAlerta("Cliente guardado exitosamente");

        } catch (Exception ex) {
            mostrarAlerta("Error: " + ex.getMessage());
        }
    }

    private void limpiarCampos() {
        txtNombre.clear();
        txtEdad.clear();
        txtCedula.clear();
        txtTarjeta.clear();
        txtVehiculo.clear();
        dpInicio.setValue(null);
        dpFin.setValue(null);
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, mensaje, ButtonType.OK);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}