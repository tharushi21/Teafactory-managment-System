package lk.ijse.teafactory.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class ProductPageController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private ImageView image;

    @FXML
    void GoToBackOnAction(ActionEvent event) {
        System.out.println("Back button clicked");
        // Optional: add your back button logic here
    }

    @FXML
    void GoToItemOnAction(ActionEvent event) {
        System.out.println("Go to Item clicked");
        navigateTo("/view/Item.fxml");
    }

    @FXML
    void GoToProductOnAction(ActionEvent event) {
        System.out.println("Go to Finished Product clicked");
        navigateTo("/view/FinishedProduct.fxml");
    }

    private void navigateTo(String path) {
        try {
            anchorPane.getChildren().clear();
            AnchorPane newPane = FXMLLoader.load(getClass().getResource(path));
            newPane.prefWidthProperty().bind(anchorPane.widthProperty());
            newPane.prefHeightProperty().bind(anchorPane.heightProperty());
            anchorPane.getChildren().add(newPane);
        } catch (IOException e) {
            e.printStackTrace(); // print full exception
            new Alert(Alert.AlertType.ERROR, "Something went wrong while loading " + path).show();
        }
    }

}
