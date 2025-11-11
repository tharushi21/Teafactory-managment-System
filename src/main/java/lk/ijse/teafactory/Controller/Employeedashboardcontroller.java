//package lk.ijse.teafactory.Controller;
//
//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.fxml.FXMLLoader;
//import javafx.scene.Parent;
//import javafx.scene.control.Alert;
//import javafx.scene.image.ImageView;
//import javafx.scene.layout.AnchorPane;
//
//import java.io.IOException;
//
//public class Employeedashboardcontroller {
//
//    @FXML
//    private AnchorPane anchor;
//
//
//    @FXML
//    private ImageView ancimage;
//
//    @FXML
//    void GoToBackOnAction(ActionEvent event) {
//        navigateTo("/view/Employeedashboard.fxml");
//
//    }
//
//    @FXML
//    void GoToattendanceOnAction(ActionEvent event) {
//    navigateTo("/view/Attendance.fxml");    }
//
//    @FXML
//    void GoToemployeeOnAction(ActionEvent event) {
//
//        navigateTo("/view/Employee.fxml");
//    }
//
//    @FXML
//    void GoTosalaryOnAction(ActionEvent event) {
//
//        navigateTo("/view/Salary.fxml");
//    }
//    private void navigateTo(String path) {
//        try {
//            anchor.getChildren().clear();
//           AnchorPane  anchorPane= FXMLLoader.load(getClass().getResource(path));
//
//            anchorPane.prefWidthProperty().bind(anchor.widthProperty());
//            anchorPane.prefHeightProperty().bind(anchor.heightProperty());
//            anchor.getChildren().add(anchorPane);
//        } catch (IOException e) {
//            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
//            e.printStackTrace();
//        }
//    }
//
//}
package lk.ijse.teafactory.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;

public class Employeedashboardcontroller {

    @FXML
    private AnchorPane anchor;

    @FXML
    void GoToBackOnAction(ActionEvent event) {
        navigateTo("/view/Employeedashboard.fxml");
    }

    @FXML
    void GoToattendanceOnAction(ActionEvent event) {
        navigateTo("/view/Attendance.fxml");
    }

    @FXML
    void GoToemployeeOnAction(ActionEvent event) {
        navigateTo("/view/Employee.fxml");
    }

    @FXML
    void GoTosalaryOnAction(ActionEvent event) {
        navigateTo("/view/Salary.fxml");
    }

    //    private void navigateTo(String path) {
//        try {
//            anchor.getChildren().clear();
//
//            URL fxmlLocation = getClass().getResource(path);
//            if (fxmlLocation == null) {
//                System.out.println("FXML file not found: " + path);
//                new Alert(Alert.AlertType.ERROR, "FXML file not found: " + path).show();
//                return;
//            }
//
//            AnchorPane anchorPane = FXMLLoader.load(fxmlLocation);
//
//            anchorPane.prefWidthProperty().bind(anchor.widthProperty());
//            anchorPane.prefHeightProperty().bind(anchor.heightProperty());
//
//            anchor.getChildren().add(anchorPane);
//        } catch (IOException e) {
//            new Alert(Alert.AlertType.ERROR, "Something went wrong while loading the page").show();
//            e.printStackTrace();
//        }
//    }
    private void navigateTo(String path) {
        try {
            System.out.println("Loading FXML: " + path);
            anchor.getChildren().clear();

            URL fxmlLocation = getClass().getResource(path);
            if (fxmlLocation == null) {
                System.out.println("FXML file not found: " + path);
                new Alert(Alert.AlertType.ERROR, "FXML file not found: " + path).show();
                return;
            } else {
                System.out.println("FXML found at: " + fxmlLocation.toExternalForm());
            }

            AnchorPane anchorPane = FXMLLoader.load(fxmlLocation);
            anchorPane.prefWidthProperty().bind(anchor.widthProperty());
            anchorPane.prefHeightProperty().bind(anchor.heightProperty());

            anchor.getChildren().add(anchorPane);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Something went wrong while loading the page").show();
            e.printStackTrace();
        }
    }
}

