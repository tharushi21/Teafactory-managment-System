package lk.ijse.teafactory.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class Idashboardpagecontroller {

    @FXML
    private AnchorPane anc;

    @FXML
    private ImageView image;

    @FXML
    void GoToBackOnAction(ActionEvent event) {
        navigateTo("/view/Dashboard.fxml");

    }

    @FXML
    void GoToInventoryOnAction(ActionEvent event) {

        navigateTo("/view/Inventory.fxml");
    }

    @FXML
    void GoToStockOnAction(ActionEvent event) {

        navigateTo("/view/Stock.fxml");
    }

    @FXML
    void GoToSupplierOnAction(ActionEvent event) {

        navigateTo("/view/Supplier.fxml");

    }


    private void navigateTo(String path) {
        try {
            anc.getChildren().clear();
            AnchorPane  anchorPane= FXMLLoader.load(getClass().getResource(path));

            anchorPane.prefWidthProperty().bind(anc.widthProperty());
            anchorPane.prefHeightProperty().bind(anc.heightProperty());
            anc.getChildren().add(anchorPane);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
            e.printStackTrace();
        }
    }

}
