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
import lk.ijse.teafactory.bo.custom.ItemBO;
import lk.ijse.teafactory.dto.Itemdto;
import lk.ijse.teafactory.dto.Tm.ItemTm;
import lk.ijse.teafactory.model.ItemModel;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;
import java.util.ResourceBundle;

public class ItemPageController implements Initializable {
    private final ItemModel itemmodel = new ItemModel();
    private final ItemBO itemBO = BOFactory.getInstance().getBO(BOTypes.ITEM);

    @FXML
    private AnchorPane AnchorPane;

    @FXML
    private TableView<ItemTm> Table;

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
    private ComboBox<String> cmbtype;

    @FXML
    private TableColumn<ItemTm, String> colid;

    @FXML
    private TableColumn<ItemTm, String> colname;

    @FXML
    private TableColumn<ItemTm, Double> colprise;

    @FXML
    private TableColumn<ItemTm, Integer> colqty;

    @FXML
    private TableColumn<ItemTm, String> coltype;

    @FXML
    private ImageView image;

    @FXML
    private Label lblid;

    @FXML
    private TextField txtname;

    @FXML
    private TextField txtprise;

    @FXML
    private TextField txtqty;

    @FXML
    void GoTodeleteOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this item?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> response = alert.showAndWait();

        if (response.isPresent() && response.get() == ButtonType.YES) {
            try {
                String itemId = lblid.getText();
                boolean isDeleted =itemBO.delete(itemId);

                if (isDeleted) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Item deleted successfully").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Failed to delete item").show();
                }
            } catch (SQLException e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Error occurred while deleting item").show();
            }
        }
    }

    private void resetPage() throws SQLException {
        loadNextId();
        loadTableData();

        btndalete.setDisable(true);
        btnupdate.setDisable(true);
        btnsave.setDisable(false);

        lblid.setText("");
        txtname.setText("");
        cmbtype.setValue(null);
        txtprise.setText("");
        txtqty.setText("");
        Table.getSelectionModel().clearSelection();
    }

    private void loadTableData() {
        ArrayList<Itemdto> itemdtoArrayList = itemBO.getAllitem();
        ObservableList<ItemTm> list = FXCollections.observableArrayList();

        for (Itemdto itemdto : itemdtoArrayList) {
            ItemTm itemTm = new ItemTm(
                    itemdto.getItemId(), itemdto.getItemName(), itemdto.getItemType(),
                    itemdto.getUnitPrice(), itemdto.getQuantity()
            );
            list.add(itemTm);
        }
        Table.setItems(list);
    }

    @FXML
    void GoToreportOnAction(ActionEvent event) {

    }

    @FXML
    void GoToresertOnAction(ActionEvent event) throws SQLException {
        resetPage();
    }

    private void loadNextId() throws SQLException {
        String nextId = itemBO.getNextId();
        lblid.setText(nextId);
    }

    @FXML
    void GoTosaveOnAction(ActionEvent event) {
        try {
            String itemId = lblid.getText();
            String itemName = txtname.getText();
            String itemType = cmbtype.getValue();
            double unitPrice = Double.parseDouble(txtprise.getText());
            int quantity = Integer.parseInt(txtqty.getText());

            Itemdto itemdto = new Itemdto(itemId, itemName, itemType, unitPrice, quantity);

            boolean isSaved =itemBO.save(itemdto);
            if (isSaved) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Item saved successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Item save failed").show();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to save item").show();
        }
    }

    @FXML
    void GoToupdateOnAction(ActionEvent event) {
        String itemId = lblid.getText();
        String itemName = txtname.getText();
        String itemType = cmbtype.getValue();
        double unitPrice = Double.parseDouble(txtprise.getText());
        int quantity = Integer.parseInt(txtqty.getText());

        Itemdto itemdto = new Itemdto(itemId, itemName, itemType, unitPrice, quantity);

        try {
            boolean isUpdated = itemBO.update(itemdto);
            if (isUpdated) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Item updated successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Item update failed").show();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to update item").show();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colid.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colname.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        coltype.setCellValueFactory(new PropertyValueFactory<>("itemType"));
        colprise.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colqty.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        cmbtype.setItems(FXCollections.observableArrayList(
                Arrays.asList("Tea", "Fertilizer", "Equipment", "Other")
        ));

        try {
            loadNextId();
            loadTableData();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to initialize item data").show();
        }

        Table.setOnMouseClicked(event -> {
            ItemTm selected = Table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                lblid.setText(selected.getItemId());
                txtname.setText(selected.getItemName());
                cmbtype.setValue(selected.getItemType());
                txtprise.setText(String.valueOf(selected.getUnitPrice()));
                txtqty.setText(String.valueOf(selected.getQuantity()));

                btnupdate.setDisable(false);
                btndalete.setDisable(false);
                btnsave.setDisable(true);
            }
        });
    }
}
