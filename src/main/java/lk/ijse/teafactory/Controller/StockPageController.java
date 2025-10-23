package lk.ijse.teafactory.Controller;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import lk.ijse.teafactory.bo.BOFactory;
import lk.ijse.teafactory.bo.BOTypes;
import lk.ijse.teafactory.bo.custom.StockBO;
import lk.ijse.teafactory.dto.StockDto;
import lk.ijse.teafactory.dto.Tm.StockTm;
//import lk.ijse.teafactory.model.StockModel;

import java.net.URL;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class StockPageController implements Initializable {

//    private final StockModel stockModel = new StockModel();
    private final StockBO stockBO = BOFactory.getInstance().getBO(BOTypes.STOCK);

    @FXML
    private AnchorPane AnchorPane;
    @FXML
    private ComboBox<String> cmbtype;
    @FXML
    private TableView<StockTm> table;
    @FXML
    private TableColumn<StockTm, String> coliid, colname, colnum, coltype, colsid, colsname;
    @FXML
    private TableColumn<StockTm, Integer> colqty;
    @FXML
    private TableColumn<StockTm, Double> colprice;
    @FXML
    private TableColumn<StockTm, Timestamp> collastUpdated;

    @FXML
    private Button btnsave, btnupdate, btndelete, btnresert, btnreport;
    @FXML
    private TextField txtid, txtiname, txtnum, txtqty, txtprice, txtsname;
    @FXML
    private Label lblitemid;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ObservableList<String> types = FXCollections.observableArrayList("Raw Material", "Packaging", "Finished Product");
        cmbtype.setItems(types);

        coliid.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getItemId()));
        colname.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getItemName()));
        //  colnum.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getBatchnumber()));
        coltype.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getItemType()));
        colqty.setCellValueFactory(cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getQuantity()).asObject());
        colprice.setCellValueFactory(cell -> new javafx.beans.property.SimpleDoubleProperty(cell.getValue().getUnitPrice()).asObject());
        colsid.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getStockId()));
        collastUpdated.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getLastUpdated()));
//colsname.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getSupplierName()));

        loadTableData();

        table.setOnMouseClicked(event -> {
            StockTm selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                txtid.setText(selected.getItemId());
                txtiname.setText(selected.getItemName());
                // txtnum.setText(selected.getBatchNumber());
                cmbtype.setValue(selected.getItemType());
                txtqty.setText(String.valueOf(selected.getQuantity()));
                txtprice.setText(String.valueOf(selected.getUnitPrice()));
                //txtsname.setText(selected.getSupplierName());
                lblitemid.setText(selected.getStockId());
                btnupdate.setDisable(false);
                btndelete.setDisable(false);
                btnsave.setDisable(true);
            }
        });
    }

    private void loadTableData() {
        try {
            ArrayList<StockDto> all = (ArrayList<StockDto>) stockBO.getAllStock();
            ObservableList<StockTm> list = FXCollections.observableArrayList();
            for (StockDto dto : all) {
                list.add(new StockTm(
                        dto.getStockId(), dto.getItemId(),
                        dto.getItemName(), dto.getItemType(), dto.getQuantity(),
                        dto.getUnitPrice(), dto.getTotalValue(),dto.getLastUpdated()
                ));
            }
            table.setItems(list);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load stock data").show();
        }
    }

    @FXML
    void GoTosaveOnAction(ActionEvent event) {
        try {
            StockDto dto = collectDataFromForm();
            boolean saved = stockBO.save(dto);
            if (saved) {
                loadTableData();
                resetForm();
                new Alert(Alert.AlertType.INFORMATION, "Stock saved successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Save failed").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error saving stock").show();
        }
    }

    @FXML
    void GoToupdateOnAction(ActionEvent event) {
        try {
            StockDto dto = collectDataFromForm();
            dto.setStockId(lblitemid.getText());
            boolean updated =stockBO.update(dto);
            if (updated) {
                loadTableData();
                resetForm();
                new Alert(Alert.AlertType.INFORMATION, "Stock updated successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Update failed").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error updating stock").show();
        }
    }

    @FXML
    void GoTodeleteOnAction(ActionEvent event) {
        try {
            boolean deleted = stockBO.delete(lblitemid.getText());
            if (deleted) {
                loadTableData();
                resetForm();
                new Alert(Alert.AlertType.INFORMATION, "Stock deleted").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Delete failed").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error deleting stock").show();
        }
    }

    @FXML
    void GoTorresertOnAction(ActionEvent event) {
        resetForm();
    }

    private StockDto collectDataFromForm() {
        int quantity = Integer.parseInt(txtqty.getText());
        double unitPrice = Double.parseDouble(txtprice.getText());
        double totalValue = quantity * unitPrice;

        java.sql.Timestamp lastUpdated = new java.sql.Timestamp(System.currentTimeMillis());

        return new StockDto(
                lblitemid.getText(),
                txtid.getText(),
                //     txtnum.getText(),
                txtiname.getText(),
                cmbtype.getValue(),
                quantity,
                unitPrice,
                totalValue,
                // txtsname.getText(),
                lastUpdated
        );
    }



    private void resetForm() {
        txtid.clear();
        txtiname.clear();
        //  txtnum.clear();
        txtqty.clear();
        txtprice.clear();
        //  txtsname.clear();
        cmbtype.setValue(null);
        lblitemid.setText("");
        btnsave.setDisable(false);
        btnupdate.setDisable(true);
        btndelete.setDisable(true);
        table.getSelectionModel().clearSelection();
    }

    @FXML
    void GoToreportOnAction(ActionEvent event) {
    }
}
