//package lk.ijse.teafactory.Controller;
//
//import javafx.collections.FXCollections;
//import javafx.collections.ObservableList;
//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.fxml.Initializable;
//import javafx.scene.control.*;
//import javafx.scene.control.cell.PropertyValueFactory;
//import lk.ijse.teafactory.dto.Tm.VehicleTm;
//import lk.ijse.teafactory.dto.Vehicledto;
//import lk.ijse.teafactory.model.VehicleModel;
//
//import java.net.URL;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.Optional;
//import java.util.ResourceBundle;
//
//public class VehiclePageController implements Initializable {
//
//    private final VehicleModel vehicleModel = new VehicleModel();
//
//    @FXML
//    private Button btndalete, btnreport, btnresert, btnsave, btnupdate;
//
//    @FXML
//    private Label lblvid, lblid, lblname, lblplate, lbltype;
//
//    @FXML
//    private TableView<VehicleTm> tbTable;
//
//    @FXML
//    private TableColumn<VehicleTm, Integer> tbid;
//    @FXML
//    private TableColumn<VehicleTm, String> tbname, tbplate, tbtype;
//
//    @FXML
//    private TextField txtname, txtplate, txttype;
//
//    @FXML
//    void GoTodeleteOnAction(ActionEvent event) {
//        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this vehicle?", ButtonType.YES, ButtonType.NO);
//        Optional<ButtonType> response = alert.showAndWait();
//
//        if (response.isPresent() && response.get() == ButtonType.YES) {
//            int vehicleId = Integer.parseInt(lblvid.getText());
//            try {
//                boolean isDeleted = vehicleModel.deleteVehicle(vehicleId);
//                if (isDeleted) {
//                    resetPage();
//                    new Alert(Alert.AlertType.INFORMATION, "Vehicle deleted successfully").show();
//                } else {
//                    new Alert(Alert.AlertType.ERROR, "Vehicle deletion failed").show();
//                }
//            } catch (SQLException | ClassNotFoundException e) {
//                new Alert(Alert.AlertType.ERROR, "Error deleting vehicle").show();
//                e.printStackTrace();
//            }
//        }
//    }
//
//    @FXML
//    void GoToreportOnAction(ActionEvent event) {
//        // Report feature can be implemented here later
//    }
//
//    @FXML
//    void GoToresertOnAction(ActionEvent event) {
//        txtname.clear();
//        txtplate.clear();
//        txttype.clear();
//        lblvid.setText("");
//        tbTable.getSelectionModel().clearSelection();
//
//        btnupdate.setDisable(true);
//        btndalete.setDisable(true);
//        btnsave.setDisable(false);
//    }
//
//    @FXML
//    void GoTosaveOnAction(ActionEvent event) {
//     String vehicleId = lblvid.getText();
//        String name = txtname.getText();
//        String type = txttype.getText();
//        String licensePlate = txtplate.getText();
//
//        Vehicledto vehicledto = new Vehicledto(vehicleId, name, type, licensePlate);
//        try {
//            boolean isSaved = vehicleModel.saveVehicle(vehicledto);
//            if (isSaved) {
//                resetPage();
//                new Alert(Alert.AlertType.INFORMATION, "Vehicle saved successfully").show();
//            } else {
//                new Alert(Alert.AlertType.ERROR, "Vehicle save failed").show();
//            }
//        } catch (SQLException | ClassNotFoundException e) {
//            new Alert(Alert.AlertType.ERROR, "Error saving vehicle").show();
//            e.printStackTrace();
//        }
//    }
//
//    @FXML
//    void GoToupdateOnAction(ActionEvent event) {
//        int vehicleId = Integer.parseInt(lblvid.getText());
//        String name = txtname.getText();
//        String type = txttype.getText();
//        String licensePlate = txtplate.getText();
//
//        Vehicledto vehicledto = new Vehicledto(vehicleId, name, type, licensePlate);
//
//        try {
//            boolean isUpdated = vehicleModel.updateVehicle(vehicledto);
//            if (isUpdated) {
//                resetPage();
//                new Alert(Alert.AlertType.INFORMATION, "Vehicle updated successfully").show();
//            } else {
//                new Alert(Alert.AlertType.ERROR, "Vehicle update failed").show();
//            }
//        } catch (SQLException | ClassNotFoundException e) {
//            new Alert(Alert.AlertType.ERROR, "Error updating vehicle").show();
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public void initialize(URL location, ResourceBundle resources) {
//        tbid.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
//        tbname.setCellValueFactory(new PropertyValueFactory<>("name"));
//        tbtype.setCellValueFactory(new PropertyValueFactory<>("type"));
//        tbplate.setCellValueFactory(new PropertyValueFactory<>("licensePlate"));
//
//        try {
//            loadTableData();
//        } catch (SQLException e) {
//            new Alert(Alert.AlertType.ERROR, "Failed to load vehicle data").show();
//            e.printStackTrace();
//        } catch (ClassNotFoundException e) {
//            throw new RuntimeException(e);
//        }
//
//        tbTable.setOnMouseClicked(event -> {
//            VehicleTm selected = tbTable.getSelectionModel().getSelectedItem();
//            if (selected != null) {
//                lblvid.setText(String.valueOf(selected.getVehicleId()));
//                txtname.setText(selected.getName());
//                txttype.setText(selected.getType());
//                txtplate.setText(selected.getLicensePlate());
//
//                btnupdate.setDisable(false);
//                btndalete.setDisable(true);
//                btnsave.setDisable(true);
//            }
//        });
//
//        btnupdate.setDisable(true);
//        btndalete.setDisable(true);
//    }
//
//    private void loadTableData() throws SQLException, ClassNotFoundException {
//        ArrayList<Vehicledto> vehicleList = vehicleModel.getAllVehicles();
//        ObservableList<VehicleTm> tableList = FXCollections.observableArrayList();
//
//        for (Vehicledto v : vehicleList) {
//            tableList.add(new VehicleTm(v.getVehicleId(), v.getType(), v.getName(), v.getLicensePlate()));
//        }
//        tbTable.setItems(tableList);
//    }
//
//    private void resetPage() throws SQLException, ClassNotFoundException {
//        txtname.clear();
//        txttype.clear();
//        txtplate.clear();
//        lblvid.setText("");
//        tbTable.getSelectionModel().clearSelection();
//        loadTableData();
//
//        btnupdate.setDisable(true);
//        btndalete.setDisable(true);
//        btnsave.setDisable(false);
//    }
//}
package lk.ijse.teafactory.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.teafactory.dto.Tm.VehicleTm;
import lk.ijse.teafactory.dto.Vehicledto;
import lk.ijse.teafactory.model.VehicleModel;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class VehiclePageController implements Initializable {

    private final VehicleModel vehicleModel = new VehicleModel();

    @FXML
    private Button btndalete, btnreport, btnresert, btnsave, btnupdate;

    @FXML
    private Label lblvid, lblid, lblname, lblplate, lbltype;

    @FXML
    private TableView<VehicleTm> tbTable;

    @FXML
    private TableColumn<VehicleTm, Integer> tbid;
    @FXML
    private TableColumn<VehicleTm, String> tbname, tbplate, tbtype;

    @FXML
    private TextField txtname, txtplate, txttype;

    @FXML
    void GoTodeleteOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this vehicle?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> response = alert.showAndWait();

        if (response.isPresent() && response.get() == ButtonType.YES) {
            int vehicleId = Integer.parseInt(lblvid.getText());
            try {
                boolean isDeleted = vehicleModel.deleteVehicle(vehicleId);
                if (isDeleted) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Vehicle deleted successfully").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Vehicle deletion failed").show();
                }
            } catch (SQLException | ClassNotFoundException e) {
                new Alert(Alert.AlertType.ERROR, "Error deleting vehicle").show();
                e.printStackTrace();
            }
        }
    }

    @FXML
    void GoToreportOnAction(ActionEvent event) {
        // Report feature can be implemented later
    }

    @FXML
    void GoToresertOnAction(ActionEvent event) {
        txtname.clear();
        txtplate.clear();
        txttype.clear();
        lblvid.setText("");
        tbTable.getSelectionModel().clearSelection();

        btnupdate.setDisable(true);
        btndalete.setDisable(true);
        btnsave.setDisable(false);
    }

    @FXML
    void GoTosaveOnAction(ActionEvent event) {
        String vehicleIdText = lblvid.getText();
        int vehicleId = (vehicleIdText == null || vehicleIdText.isEmpty()) ? 0 : Integer.parseInt(vehicleIdText);
        String name = txtname.getText();
        String type = txttype.getText();
        String licensePlate = txtplate.getText();

        Vehicledto vehicledto = new Vehicledto(vehicleId, name, type, licensePlate);
        try {
            boolean isSaved = vehicleModel.saveVehicle(vehicledto);
            if (isSaved) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Vehicle saved successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Vehicle save failed").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Error saving vehicle").show();
            e.printStackTrace();
        }
    }

    @FXML
    void GoToupdateOnAction(ActionEvent event) {
        int vehicleId = Integer.parseInt(lblvid.getText());
        String name = txtname.getText();
        String type = txttype.getText();
        String licensePlate = txtplate.getText();

        Vehicledto vehicledto = new Vehicledto(vehicleId, name, type, licensePlate);

        try {
            boolean isUpdated = vehicleModel.updateVehicle(vehicledto);
            if (isUpdated) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Vehicle updated successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Vehicle update failed").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Error updating vehicle").show();
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tbid.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        tbname.setCellValueFactory(new PropertyValueFactory<>("name"));
        tbtype.setCellValueFactory(new PropertyValueFactory<>("type"));
        tbplate.setCellValueFactory(new PropertyValueFactory<>("licensePlate"));

        try {
            loadTableData();
        } catch (SQLException | ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load vehicle data").show();
            e.printStackTrace();
        }

        tbTable.setOnMouseClicked(event -> {
            VehicleTm selected = tbTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                lblvid.setText(String.valueOf(selected.getVehicleId()));
                txtname.setText(selected.getName());
                txttype.setText(selected.getType());
                txtplate.setText(selected.getLicensePlate());

                btnupdate.setDisable(false);
                btndalete.setDisable(false); // ✅ FIXED
                btnsave.setDisable(true);
            }
        });

        btnupdate.setDisable(true);
        btndalete.setDisable(true);
    }

    private void loadTableData() throws SQLException, ClassNotFoundException {
        ArrayList<Vehicledto> vehicleList = vehicleModel.getAllVehicles();
        ObservableList<VehicleTm> tableList = FXCollections.observableArrayList();

        for (Vehicledto v : vehicleList) {
            tableList.add(new VehicleTm(v.getVehicleId(), v.getName(), v.getType(), v.getLicensePlate())); // ✅ FIXED order
        }
        tbTable.setItems(null); // clear old data
        tbTable.setItems(tableList); // set new data
    }

    private void resetPage() throws SQLException, ClassNotFoundException {
        txtname.clear();
        txttype.clear();
        txtplate.clear();
        lblvid.setText("");
        tbTable.getSelectionModel().clearSelection();
        loadTableData();

        btnupdate.setDisable(true);
        btndalete.setDisable(true);
        btnsave.setDisable(false);
    }
}
