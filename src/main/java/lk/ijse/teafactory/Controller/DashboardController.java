package lk.ijse.teafactory.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class DashboardController {

    @FXML
    private Button Cashier;

    @FXML
    private Button Inventory;

    @FXML
    private AnchorPane ancMain;

    @FXML
    private AnchorPane anchorpane;

    @FXML
    private Button customer;

    @FXML
    private Button employee;

    @FXML
    private Button order;

    @FXML
    private Button product;

    @FXML
    void GoToCashierOnAction(ActionEvent event) {
        navigateTo("/view/Cashier.fxml");

    }

    @FXML
    void GoToCustomerOnAction(ActionEvent event) {
        navigateTo("/view/Customer.fxml");

    }

    @FXML
    void GoToEmployeeOnAction(ActionEvent event) {
        navigateTo("/view/Employeedashboard.fxml");

    }

    @FXML
    void GoToInventoryOnAction(ActionEvent event) {
        navigateTo("/view/Inventorydashboard.fxml");

    }

    @FXML
    void GoToOrderOnAction(ActionEvent event) {
        navigateTo("/view/Orderdashboard.fxml");

    }

    @FXML
    void GoToProductOnAction(ActionEvent event) {
        navigateTo("/view/Product.fxml");

    }

    private void navigateTo(String path) {
        try {
            ancMain.getChildren().clear();
            AnchorPane pane = FXMLLoader.load(getClass().getResource(path));

            pane.prefWidthProperty().bind(ancMain.widthProperty());
            pane.prefHeightProperty().bind(ancMain.heightProperty());

            ancMain.getChildren().add(pane);
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Page not found!");
            alert.show();
            e.printStackTrace();
        }
    }

}
