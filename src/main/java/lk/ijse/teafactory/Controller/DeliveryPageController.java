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
import lk.ijse.teafactory.bo.BOFactory;
import lk.ijse.teafactory.bo.BOTypes;
import lk.ijse.teafactory.bo.custom.DeliveryBO;
import lk.ijse.teafactory.dto.Deliverydto;
import lk.ijse.teafactory.dto.Tm.DeliveryTm;


import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class DeliveryPageController implements Initializable {

    private final DeliveryBO deliveryBO = BOFactory.getInstance().getBO(BOTypes.DELIVERY);

    @FXML
    private AnchorPane Anchorpane;

    @FXML
    private TableView<DeliveryTm> Table;

    @FXML
    private TableColumn<DeliveryTm, String> colid;

    @FXML
    private TableColumn<DeliveryTm, String> colorderid;

    @FXML
    private TableColumn<DeliveryTm, Date> coldate;

    @FXML
    private TableColumn<DeliveryTm, String> colstatus;

    @FXML
    private TableColumn<DeliveryTm, String> coladdress;

    @FXML
    private TableColumn<DeliveryTm, String> colcontatct;

    @FXML
    private ImageView image;

    @FXML
    private Label lbldelivery;

    @FXML
    private TextField txtorder;

    @FXML
    private TextField txtdate;

    @FXML
    private TextField txtstatus;

    @FXML
    private TextField txtaddress;

    @FXML
    private TextField txtcontact;

    @FXML
    private Button btnsave;

    @FXML
    private Button btnupdate;

    @FXML
    private Button btndelete;

    @FXML
    private Button btnresert;

    @FXML
    private Button btnreport;

    @FXML
    void GoTodeleteOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this delivery?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.YES) {
            try {
                String deliveryId = lbldelivery.getText();
                boolean isDeleted = deliveryBO.delete(deliveryId);
                if (isDeleted) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Delivery deleted successfully").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Failed to delete delivery").show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Error deleting delivery").show();
            }
        }
    }

    @FXML
    void GoToreportOnAction(ActionEvent event) {
        // Implement report generation logic here, e.g., JasperReports
    }

    @FXML
    void GoTorresertOnAction(ActionEvent event) {
        try {
            resetPage();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error resetting the form").show();
        }
    }

    @FXML
    void GoTosaveOnAction(ActionEvent event) {
        String deliveryId = lbldelivery.getText();
        String orderId = txtorder.getText();

        Date deliveryDate;
        try {
            deliveryDate = Date.valueOf(txtdate.getText());
        } catch (IllegalArgumentException e) {
            new Alert(Alert.AlertType.ERROR, "Please enter a valid date (YYYY-MM-DD)").show();
            return;
        }

        String status = txtstatus.getText();
        String address = txtaddress.getText();
        String contact = txtcontact.getText();

        if(orderId.isEmpty() || status.isEmpty() || address.isEmpty() || contact.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all required fields").show();
            return;
        }

        Deliverydto dto = new Deliverydto(deliveryId, orderId, deliveryDate, status, address, contact);

        try {
            boolean isSaved = deliveryBO.save(dto);
            if (isSaved) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Delivery saved successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to save delivery").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error saving delivery").show();
        }
    }

    @FXML
    void GoToupdateOnAction(ActionEvent event) {
        String deliveryId = lbldelivery.getText();
        String orderId = txtorder.getText();

        Date deliveryDate;
        try {
            deliveryDate = Date.valueOf(txtdate.getText());
        } catch (IllegalArgumentException e) {
            new Alert(Alert.AlertType.ERROR, "Please enter a valid date (YYYY-MM-DD)").show();
            return;
        }

        String status = txtstatus.getText();
        String address = txtaddress.getText();
        String contact = txtcontact.getText();

        if(orderId.isEmpty() || status.isEmpty() || address.isEmpty() || contact.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all required fields").show();
            return;
        }

        Deliverydto dto = new Deliverydto(deliveryId, orderId, deliveryDate, status, address, contact);

        try {
            boolean isUpdated = deliveryBO.update(dto);
            if (isUpdated) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Delivery updated successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update delivery").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error updating delivery").show();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colid.setCellValueFactory(new PropertyValueFactory<>("deliveryId"));
        colorderid.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        coldate.setCellValueFactory(new PropertyValueFactory<>("deliveryDate"));
        colstatus.setCellValueFactory(new PropertyValueFactory<>("deliveryStatus"));
        coladdress.setCellValueFactory(new PropertyValueFactory<>("deliveryAddress"));
        colcontatct.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));

        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
        }

        Table.setOnMouseClicked(event -> {
            DeliveryTm selected = Table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                lbldelivery.setText(selected.getDeliveryId());
                txtorder.setText(selected.getOrderId());
                txtdate.setText(String.valueOf(selected.getDeliveryDate()));
                txtstatus.setText(selected.getDeliveryStatus());
                txtaddress.setText(selected.getDeliveryAddress());
                txtcontact.setText(selected.getContactNumber());

                btnupdate.setDisable(false);
                btndelete.setDisable(false);
                btnsave.setDisable(true);
            }
        });
    }

    private void resetPage() throws SQLException, ClassNotFoundException {
        loadNextId();
        loadTableData();

        btnsave.setDisable(false);
        btndelete.setDisable(true);
        btnupdate.setDisable(true);

        lbldelivery.setText("");
        txtorder.clear();
        txtdate.clear();
        txtstatus.clear();
        txtaddress.clear();
        txtcontact.clear();

        Table.getSelectionModel().clearSelection();
    }

    private void loadNextId() throws SQLException {
        String nextId = deliveryBO.getNextId();
        lbldelivery.setText(nextId);
    }

    private void loadTableData() throws SQLException, ClassNotFoundException {
        ArrayList<Deliverydto> dtoList = deliveryBO.getAllDelivery();
        ObservableList<DeliveryTm> tmList = FXCollections.observableArrayList();

        for (Deliverydto dto : dtoList) {
            DeliveryTm tm = new DeliveryTm(
                    dto.getDeliveryId(),
                    dto.getOrderId(),
                    dto.getDeliveryDate(),
                    dto.getDeliveryStatus(),
                    dto.getDeliveryAddress(),
                    dto.getContactNumber()
            );
            tmList.add(tm);
        }

        Table.setItems(tmList);
    }
}
