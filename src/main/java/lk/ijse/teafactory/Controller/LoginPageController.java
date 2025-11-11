package lk.ijse.teafactory.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
//import lk.ijse.teafactory.model.LoginModel;

public class LoginPageController {

    @FXML
    private AnchorPane anchorpane;

    @FXML
    private AnchorPane ancpane1;

    @FXML
    private ImageView image;

    @FXML
    private ImageView txtimage;

    @FXML
    private TextField txtpassword;

    @FXML
    private TextField txtusername;

    @FXML
    void GoToLoginOnAction(ActionEvent event) {
        String usename = txtusername.getText();
        String Password = txtpassword.getText();

        if (usename.equals("ttt")&& Password.equals("123")){
            navigateTo("/view/Dashboard.fxml");

        }else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("error");
            alert.setHeaderText(null);
            alert.setContentText("Invalid username or password");
            alert.show();
        }
    }

    private void navigateTo(String path) {
        try {
            ancpane1.getChildren().clear();
            Parent root = FXMLLoader.load(getClass().getResource(path));
            ancpane1.getChildren().add(root);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Failed to load the dashboard.");

        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Login Error");
        alert.setContentText(message);
        alert.show();
    }
}




