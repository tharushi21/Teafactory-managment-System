package lk.ijse.teafactory.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import lk.ijse.teafactory.dto.Supplierdto;
import lk.ijse.teafactory.dto.Tm.SupplierTm;
import lk.ijse.teafactory.model.SupplierModel;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class SupplierPageController implements Initializable {

    private final SupplierModel supplierModel = new SupplierModel();

    @FXML
    private AnchorPane ancpane1;

    @FXML
    private AnchorPane ancpane2;

    @FXML
    private Button btndalete;

    @FXML
    private Button btnreport;

    @FXML
    private Button btnresert;

    @FXML
    private Button btnsave;

    @FXML
    private Button btnupdate;

    @FXML
    private Label lbladdress;

    @FXML
    private Label lblcontact;

    @FXML
    private Label lblid;

    @FXML
    private Label lblname;
    @FXML
    private Label lblsupplier;

    @FXML
    private TableView<SupplierTm> tbTable;

    @FXML
    private TableColumn<SupplierTm, Integer> tbid;

    @FXML
    private TableColumn<SupplierTm, String> tbname;

    @FXML
    private TableColumn<SupplierTm, String> tbcontact;

    @FXML
    private TableColumn<SupplierTm, String> tbaddress;

    @FXML
    private TextField txtaddress;

    @FXML
    private TextField txtcontact;

    @FXML
    private ImageView txtiamge;
    @FXML
    private TextField txtid;

    @FXML
    private TextField txtname;

    @FXML
    void GoTodeleteOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete this supplier?",
                ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> response = alert.showAndWait();

        if (response.isPresent() && response.get() == ButtonType.YES) {
            try {
                int supplierId = Integer.parseInt(lblsupplier.getText());
                boolean isDeleted = supplierModel.deleteSupplier(supplierId);
                if (isDeleted) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Supplier deleted successfully").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Supplier delete failed").show();
                }
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, "Failed to delete supplier").show();
                e.printStackTrace();
            }
        }
    }

    @FXML
    void GoToreportOnAction(ActionEvent event) {
        // Implement report generation logic here if needed
    }

    @FXML
    void GoToresertOnAction(ActionEvent event) {
        try {
            loadNextId();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        txtname.clear();
        txtcontact.clear();
        txtaddress.clear();
        tbTable.getSelectionModel().clearSelection();

        btnsave.setDisable(false);
        btnupdate.setDisable(true);
        btndalete.setDisable(true);
    }

    @FXML
    void GoTosaveOnAction(ActionEvent event) {
        try {
            int supplierId = Integer.parseInt(lblsupplier.getText());
            String name = txtname.getText();
            String contactPerson = txtcontact.getText(); // assuming contactPerson and contact are same
            String address = txtaddress.getText();

            Supplierdto supplierdto = new Supplierdto(supplierId, name, contactPerson, contactPerson, address);

            boolean isSaved = supplierModel.saveSupplier(supplierdto);

            if (isSaved) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Supplier saved successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to save supplier").show();
            }
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Invalid supplier ID").show();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to save supplier").show();
        }
    }

    @FXML
    void GoToupdateOnAction(ActionEvent event) {
        try {
            int supplierId = Integer.parseInt(lblsupplier.getText());
            String name = txtname.getText();
            String contactPerson = txtcontact.getText(); // same assumption
            String address = txtaddress.getText();

            Supplierdto supplierdto = new Supplierdto(supplierId, name, contactPerson, contactPerson, address);

            boolean isUpdated = supplierModel.updateSupplier(supplierdto);

            if (isUpdated) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Supplier updated successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update supplier").show();
            }
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Invalid supplier ID").show();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to update supplier").show();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        tbid.setCellValueFactory(new PropertyValueFactory<>("supplierId"));
        tbname.setCellValueFactory(new PropertyValueFactory<>("name"));
        tbcontact.setCellValueFactory(new PropertyValueFactory<>("contactPerson"));
        tbaddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        try {
            loadNextId();
            loadTableData();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load data").show();
        }

        tbTable.setOnMouseClicked(event -> {
            SupplierTm selected = tbTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                // lblid.setText(String.valueOf(selected.getSupplierId()));
                lblsupplier.setText(String.valueOf(selected.getSupplierId()));
                txtname.setText(selected.getName());
                txtcontact.setText(selected.getContactPerson());
                txtaddress.setText(selected.getAddress());

                btnupdate.setDisable(false);
                btndalete.setDisable(false);
                btnsave.setDisable(true);
            }
        });

        btnupdate.setDisable(true);
        btndalete.setDisable(true);
    }

    private void resetPage() throws SQLException, ClassNotFoundException {
        loadNextId();
        loadTableData();

        btnsave.setDisable(false);
        btnupdate.setDisable(true);
        btndalete.setDisable(true);

        txtname.clear();
        txtcontact.clear();
        txtaddress.clear();
        lblsupplier.setText("");
        txtid.clear();

        tbTable.getSelectionModel().clearSelection();
    }

    private void loadTableData() throws SQLException, ClassNotFoundException {
        ArrayList<Supplierdto> suppliers = supplierModel.getAllSuppliers();
        ObservableList<SupplierTm> list = FXCollections.observableArrayList();

        for (Supplierdto s : suppliers) {
            list.add(new SupplierTm(
                    s.getSupplierId(),
                    s.getName(),
                    s.getContactPerson(),
                    s.getPhoneNumber(),
                    s.getAddress()
            ));
        }

        tbTable.setItems(list);
    }

    private void loadNextId() throws SQLException, ClassNotFoundException {
        int nextId = supplierModel.getNextId();
        lblid.setText(String.valueOf(nextId));
        //  txtid.setText(String.valueOf(nextId));
    }
}
