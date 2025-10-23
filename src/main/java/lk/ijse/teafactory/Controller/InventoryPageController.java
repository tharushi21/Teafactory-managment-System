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
import lk.ijse.teafactory.bo.custom.InventoryBO;
import lk.ijse.teafactory.dto.InventoryDto;
import lk.ijse.teafactory.dto.Tm.InventoryTm;


import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class InventoryPageController implements Initializable {

    private final InventoryBO inventoryBO = BOFactory.getInstance().getBO(BOTypes.INVENTORY);

    @FXML
    private AnchorPane Anchorpane;

    @FXML
    private Button btndelete, btnreport, btnresert, btnsave, btnupdate;

    @FXML
    private TableColumn<InventoryTm, String> colItemId;

    @FXML
    private TableColumn<InventoryTm, Integer> colQuantity;

    @FXML
    private TableColumn<InventoryTm, String> colStockLevel;

    @FXML
    private TableColumn<InventoryTm, String> colTeaType;

    @FXML
    private ImageView image;

    @FXML
    private Label lblid;

    @FXML
    private TableView<InventoryTm> tblInventory;

    @FXML
    private TextField txtlevel, txtqty, txttype;

    @FXML
    void GoTodeleteOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this item?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> response = alert.showAndWait();

        if (response.isPresent() && response.get() == ButtonType.YES) {
            try {
                String itemId = lblid.getText();
                boolean isDeleted =inventoryBO.delete(itemId);
                if (isDeleted) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Item deleted successfully").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Item deletion failed").show();
                }
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, "Failed to delete item").show();
                e.printStackTrace();
            }
        }
    }

    @FXML
    void GoToreportOnAction(ActionEvent event) {
        // Report functionality placeholder
    }

    @FXML
    void GoTorresertOnAction(ActionEvent event) {
        try {
            loadNextId();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        txttype.clear();
        txtqty.clear();
        txtlevel.clear();
        tblInventory.getSelectionModel().clearSelection();
    }

    @FXML
    void GoTosaveOnAction(ActionEvent event) {
        String itemId = lblid.getText();
        String teaType = txttype.getText();
        int quantity = Integer.parseInt(txtqty.getText());
        String stockLevel = txtlevel.getText();

        InventoryDto dto = new InventoryDto(itemId, teaType, quantity, stockLevel);

        try {
            boolean isSaved = inventoryBO.save(dto);
            if (isSaved) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Item saved successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Item save failed").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to save item").show();
        }
    }

    @FXML
    void GoToupdateOnAction(ActionEvent event) {
        String itemId = lblid.getText();
        String teaType = txttype.getText();
        int quantity = Integer.parseInt(txtqty.getText());
        String stockLevel = txtlevel.getText();

        InventoryDto dto = new InventoryDto(itemId, teaType, quantity, stockLevel);

        try {
            boolean isUpdated = inventoryBO.update(dto);
            if (isUpdated) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Item updated successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Item update failed").show();
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to update item").show();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colItemId.setCellValueFactory(new PropertyValueFactory<>("item_id"));
        colTeaType.setCellValueFactory(new PropertyValueFactory<>("tea_type"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colStockLevel.setCellValueFactory(new PropertyValueFactory<>("stock_level"));

        try {
            loadNextId();
            loadTableData();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load inventory data").show();
        }

        tblInventory.setOnMouseClicked(event -> {
            InventoryTm selected = tblInventory.getSelectionModel().getSelectedItem();
            if (selected != null) {
                lblid.setText(selected.getItem_id());
                txttype.setText(selected.getTea_type());
                txtqty.setText(String.valueOf(selected.getQuantity()));
                txtlevel.setText(selected.getStock_level());

                btnupdate.setDisable(false);
                btndelete.setDisable(false);
                btnsave.setDisable(true);
            }
        });
    }

    private void resetPage() throws SQLException, ClassNotFoundException {
        loadNextId();
        loadTableData();

        btndelete.setDisable(true);
        btnupdate.setDisable(true);
        btnsave.setDisable(false);

        lblid.setText("");
        txttype.clear();
        txtqty.clear();
        txtlevel.clear();
    }

    private void loadTableData() throws SQLException, ClassNotFoundException {
        ArrayList<InventoryDto> list = inventoryBO.getAllItems();
        ObservableList<InventoryTm> tmList = FXCollections.observableArrayList();

        for (InventoryDto dto : list) {
            tmList.add(new InventoryTm(dto.getItem_id(), dto.getTea_type(), dto.getQuantity(), dto.getStock_level()));
        }

        tblInventory.setItems(tmList);
    }

    private void loadNextId() throws SQLException {
        String nextId = inventoryBO.getNextItemId();
        lblid.setText(nextId);
    }
}
