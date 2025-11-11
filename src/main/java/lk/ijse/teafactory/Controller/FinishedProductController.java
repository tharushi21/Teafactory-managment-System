//package lk.ijse.teafactory.Controller;
//
//import javafx.collections.FXCollections;
//import javafx.collections.ObservableList;
//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.fxml.Initializable;
//import javafx.scene.control.*;
//import lk.ijse.teafactory.dto.FinishedProductdto;
//import lk.ijse.teafactory.model.FinishedProductModel;
//
//import java.net.URL;
//import java.sql.SQLException;
//import java.time.LocalDate;
//import java.util.ResourceBundle;
//
//public class FinishedProductController implements Initializable {
//
//    @FXML
//    private TableView<FinishedProductdto> tblProducts;
//
//    @FXML
//    private TableColumn<FinishedProductdto, Integer> colId;
//
//    @FXML
//    private TableColumn<FinishedProductdto, String> colName;
//
//    @FXML
//    private TableColumn<FinishedProductdto, String> colBatch;
//
//    @FXML
//    private TableColumn<FinishedProductdto, Integer> colQuantity;
//
//    @FXML
//    private TableColumn<FinishedProductdto, LocalDate> colExpiry;
//
//    @FXML
//    private TextField txtId;
//
//    @FXML
//    private TextField txtName;
//
//    @FXML
//    private TextField txtBatch;
//
//    @FXML
//    private TextField txtQuantity;
//
//    @FXML
//    private DatePicker dpExpiry;
//
//    private ObservableList<FinishedProductdto> productList = FXCollections.observableArrayList();
//
//    @FXML
//    public void initialize() {
//        colId.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getProductId()));
//        colName.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
//        colBatch.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getBatchNumber()));
//        colQuantity.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getQuantity()));
//        colExpiry.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getExpiryDate()));
//
//        loadAllProducts();
//    }
//
//    private void loadAllProducts() {
//        productList.clear();
//        try {
//            productList.addAll(FinishedProductModel.getAll());
//            tblProducts.setItems(productList);
//        } catch (SQLException e) {
//            showAlert("Error", "Failed to load products: " + e.getMessage(), Alert.AlertType.ERROR);
//        }
//    }
//
//    @FXML
//    void btnAddOnAction(ActionEvent event) {
//        try {
//            FinishedProductdto dto = new FinishedProductdto(
//                    Integer.parseInt(txtId.getText()),
//                    txtName.getText(),
//                    txtBatch.getText(),
//                    Integer.parseInt(txtQuantity.getText()),
//                    dpExpiry.getValue()
//            );
//
//            if (FinishedProductModel.save(dto)) {
//                showAlert("Success", "Product added successfully!", Alert.AlertType.INFORMATION);
//                loadAllProducts();
//                clearFields();
//            }
//        } catch (Exception e) {
//            showAlert("Error", "Failed to add product: " + e.getMessage(), Alert.AlertType.ERROR);
//        }
//    }
//
//    @FXML
//    void btnUpdateOnAction(ActionEvent event) {
//        try {
//            FinishedProductdto dto = new FinishedProductdto(
//                    Integer.parseInt(txtId.getText()),
//                    txtName.getText(),
//                    txtBatch.getText(),
//                    Integer.parseInt(txtQuantity.getText()),
//                    dpExpiry.getValue()
//            );
//
//            if (FinishedProductModel.update(dto)) {
//                showAlert("Success", "Product updated successfully!", Alert.AlertType.INFORMATION);
//                loadAllProducts();
//                clearFields();
//            }
//        } catch (Exception e) {
//            showAlert("Error", "Failed to update product: " + e.getMessage(), Alert.AlertType.ERROR);
//        }
//    }
//
//    @FXML
//    void btnDeleteOnAction(ActionEvent event) {
//        try {
//            int id = Integer.parseInt(txtId.getText());
//            if (FinishedProductModel.delete(id)) {
//                showAlert("Success", "Product deleted successfully!", Alert.AlertType.INFORMATION);
//                loadAllProducts();
//                clearFields();
//            }
//        } catch (Exception e) {
//            showAlert("Error", "Failed to delete product: " + e.getMessage(), Alert.AlertType.ERROR);
//        }
//    }
//
//    private void clearFields() {
//        txtId.clear();
//        txtName.clear();
//        txtBatch.clear();
//        txtQuantity.clear();
//        dpExpiry.setValue(null);
//    }
//
//    private void showAlert(String title, String content, Alert.AlertType type) {
//        new Alert(type, content).show();
//    }
//
//    @Override
//    public void initialize(URL url, ResourceBundle resourceBundle) {
//
//    }
//}
package lk.ijse.teafactory.Controller;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import lk.ijse.teafactory.dto.FinishedProductdto;
import lk.ijse.teafactory.model.FinishedProductModel;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class FinishedProductController implements Initializable {
    @FXML
    private AnchorPane anchorPane;

    @FXML
    private TableView<FinishedProductdto> tblProducts;

    @FXML
    private TableColumn<FinishedProductdto, Integer> colId;

    @FXML
    private TableColumn<FinishedProductdto, String> colName;

    @FXML
    private TableColumn<FinishedProductdto, String> colBatch;

    @FXML
    private TableColumn<FinishedProductdto, Integer> colQuantity;

    @FXML
    private TableColumn<FinishedProductdto, LocalDate> colExpiry;

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtBatch;

    @FXML
    private TextField txtQuantity;

    @FXML
    private DatePicker dpExpiry;

    private ObservableList<FinishedProductdto> productList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colId.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getProductId()));
        colName.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        colBatch.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getBatchNumber()));
        colQuantity.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getQuantity()));
        colExpiry.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getExpiryDate()));

        loadAllProducts();
    }

    private void loadAllProducts() {
        productList.clear();
        try {
            productList.addAll(FinishedProductModel.getAll());
            tblProducts.setItems(productList);
        } catch (SQLException e) {
            showAlert("Error", "Failed to load products: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    void btnAddOnAction(ActionEvent event) {
        try {
            FinishedProductdto dto = new FinishedProductdto(
                    Integer.parseInt(txtId.getText()),
                    txtName.getText(),
                    txtBatch.getText(),
                    Integer.parseInt(txtQuantity.getText()),
                    dpExpiry.getValue()
            );

            if (FinishedProductModel.save(dto)) {
                showAlert("Success", "Product added successfully!", Alert.AlertType.INFORMATION);
                loadAllProducts();
                clearFields();
            } else {
                showAlert("Failed", "Could not add product.", Alert.AlertType.ERROR);
            }
        } catch (Exception e) {
            showAlert("Error", "Failed to add product: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        try {
            FinishedProductdto dto = new FinishedProductdto(
                    Integer.parseInt(txtId.getText()),
                    txtName.getText(),
                    txtBatch.getText(),
                    Integer.parseInt(txtQuantity.getText()),
                    dpExpiry.getValue()
            );

            if (FinishedProductModel.update(dto)) {
                showAlert("Success", "Product updated successfully!", Alert.AlertType.INFORMATION);
                loadAllProducts();
                clearFields();
            } else {
                showAlert("Failed", "Could not update product.", Alert.AlertType.ERROR);
            }
        } catch (Exception e) {
            showAlert("Error", "Failed to update product: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        try {
            int id = Integer.parseInt(txtId.getText());
            if (FinishedProductModel.delete(id)) {
                showAlert("Success", "Product deleted successfully!", Alert.AlertType.INFORMATION);
                loadAllProducts();
                clearFields();
            } else {
                showAlert("Failed", "Could not delete product.", Alert.AlertType.ERROR);
            }
        } catch (Exception e) {
            showAlert("Error", "Failed to delete product: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void clearFields() {
        txtId.clear();
        txtName.clear();
        txtBatch.clear();
        txtQuantity.clear();
        dpExpiry.setValue(null);
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.show();
    }
}
