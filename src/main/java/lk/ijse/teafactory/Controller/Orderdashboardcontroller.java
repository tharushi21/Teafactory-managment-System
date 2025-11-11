package lk.ijse.teafactory.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class Orderdashboardcontroller {

    @FXML
    private ImageView anc1;
    @FXML
    private AnchorPane anchor;

    @FXML
    void GoTodeliveryOnAction(ActionEvent event) {
        navigateTo("/view/Delivery.fxml");

    }

    @FXML
    void GoToorderOnAction(ActionEvent event) {
        navigateTo("/view/Order.fxml");

    }

    @FXML
    void GoTopaymentOnAction(ActionEvent event) {
        navigateTo("/view/Payment.fxml");

    }

    @FXML
    void GoTovehicleOnAction(ActionEvent event) {
        navigateTo("/view/Vehicle.fxml");

    }
    private void navigateTo(String path) {
        try {
            anchor.getChildren().clear();
            AnchorPane anchorPane= FXMLLoader.load(getClass().getResource(path));

            anchorPane.prefWidthProperty().bind(anchor.widthProperty());
            anchorPane.prefHeightProperty().bind(anchor.heightProperty());
            anchor.getChildren().add(anchorPane);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
            e.printStackTrace();
        }
    }

    public void GoToBackOnAction(ActionEvent actionEvent) {
        navigateTo("/view/Dashboard.fxml");
    }
}
