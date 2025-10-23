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
import lk.ijse.teafactory.bo.custom.FinishedProductBO;
import lk.ijse.teafactory.dto.FinishedProductdto;
import lk.ijse.teafactory.dto.Tm.FinishedProductTm;
import lk.ijse.teafactory.entity.FinishedProduct;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class FinishedProductPageController implements Initializable {

    private final FinishedProductBO finishedProductBO = BOFactory.getInstance().getBO(BOTypes.FINISHED_PRODUCT);

    @FXML private AnchorPane ancpane1;
    @FXML private AnchorPane ancpane2;
    @FXML private Button btndelete;
    @FXML private Button btnreport;
    @FXML private Button btnresert;
    @FXML private Button btnsave;
    @FXML private Button btnupdate;
    @FXML private TextField txtDate;
    @FXML private Label lblDate;
    @FXML private Label lblId;
    @FXML private Label lblName;
    @FXML private Label lblfishedid;
    @FXML private Label lblnumber;
    @FXML private Label lblquantity;
    @FXML private TableView<FinishedProductTm> tbTable;
    @FXML private TableColumn<FinishedProductTm, Integer> tbid;
    @FXML private TableColumn<FinishedProductTm, String> tbname;
    @FXML private TableColumn<FinishedProductTm, String> tbnumber;
    @FXML private TableColumn<FinishedProductTm, Integer> tbqty;
    @FXML private TableColumn<FinishedProductTm, LocalDate> tbdate;
    @FXML private TextField txtId;
    @FXML private TextField txtName;
    @FXML private ImageView txtimage;
    @FXML private TextField txtnumber;
    @FXML private TextField txtquantity;

    @FXML
    void GoTodeleteOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this finished product?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> response = alert.showAndWait();

        if (response.isPresent() && response.get() == ButtonType.YES) {
            try {
                int productId = Integer.parseInt(txtId.getText());
                boolean isDeleted = finishedProductBO.delete(String.valueOf(productId));
                if (isDeleted) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Finished product deleted successfully").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Failed to delete finished product").show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Error deleting finished product").show();
            }
        }
    }

    @FXML
    void GoTorresertOnAction(ActionEvent event) {
        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void GoTosaveOnAction(ActionEvent event) {
        try {
            int productId = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            String batchNumber = txtnumber.getText();
            int quantity = Integer.parseInt(txtquantity.getText());
            LocalDate expiryDate = LocalDate.parse(txtDate.getText());

            FinishedProductdto dto = new FinishedProductdto(productId, name, batchNumber, quantity, expiryDate);

            boolean isSaved = finishedProductBO.save(dto);
            if (isSaved) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Finished product saved successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to save finished product").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error saving finished product. Please check your inputs.").show();
        }
    }

    @FXML
    void GoToupdateOnAction(ActionEvent event) {
        try {
            int productId = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            String batchNumber = txtnumber.getText();
            int quantity = Integer.parseInt(txtquantity.getText());
            LocalDate expiryDate = LocalDate.parse(txtDate.getText());

            FinishedProductdto dto = new FinishedProductdto(productId, name, batchNumber, quantity, expiryDate);

            boolean isUpdated = finishedProductBO.update(dto);
            if (isUpdated) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Finished product updated successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update finished product").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error updating finished product. Please check your inputs.").show();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        tbid.setCellValueFactory(new PropertyValueFactory<>("productId"));
        tbname.setCellValueFactory(new PropertyValueFactory<>("name"));
        tbnumber.setCellValueFactory(new PropertyValueFactory<>("batchNumber"));
        tbqty.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        tbdate.setCellValueFactory(new PropertyValueFactory<>("expiryDate"));

        try {
            loadNextId();
            loadTableData();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load data").show();
        }

        tbTable.setOnMouseClicked(event -> {
            FinishedProductTm selected = tbTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                txtId.setText(String.valueOf(selected.getProductId()));
                txtName.setText(selected.getName());
                txtnumber.setText(selected.getBatchNumber());
                txtquantity.setText(String.valueOf(selected.getQuantity()));
                txtDate.setText(selected.getExpiryDate().toString());

                btnupdate.setDisable(false);
                btndelete.setDisable(false);
                btnsave.setDisable(true);
            }
        });
    }

    private void loadTableData() throws SQLException, ClassNotFoundException {
        List<FinishedProduct> finishedProductList = finishedProductBO.getAll();
        ObservableList<FinishedProductTm> list = FXCollections.observableArrayList();

        for (FinishedProduct dto : finishedProductList) {
            FinishedProductTm tm = new FinishedProductTm(dto.getProductId(), dto.getName(), dto.getBatchNumber(),
                    dto.getQuantity(), dto.getExpiryDate());
            list.add(tm);
        }
        tbTable.setItems(list);
    }

    private void loadNextId() throws SQLException, ClassNotFoundException {
        int nextId = Integer.parseInt(finishedProductBO.getNextId());
        txtId.setText(String.valueOf(nextId));

        btnsave.setDisable(false);
        btnupdate.setDisable(true);
        btndelete.setDisable(true);
    }

    private void resetPage() throws SQLException, ClassNotFoundException {
        loadNextId();
        loadTableData();

        txtName.clear();
        txtnumber.clear();
        txtquantity.clear();
        txtDate.clear();

        tbTable.getSelectionModel().clearSelection();

        btnsave.setDisable(false);
        btnupdate.setDisable(true);
        btndelete.setDisable(true);
    }

    public void GoToreportOnAction(ActionEvent actionEvent) {
    }
}
