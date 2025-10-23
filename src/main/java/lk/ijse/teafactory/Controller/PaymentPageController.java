package lk.ijse.teafactory.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class PaymentPageController {

    @FXML
    private AnchorPane ancpane2;

    @FXML
    private Button btndelete;

    @FXML
    private Button btnreport;

    @FXML
    private Button btnresert;

    @FXML
    private Button btnsave;

    @FXML
    private Button btnupdate;

    @FXML
    private Label lblamount;

    @FXML
    private Label lbldate;

    @FXML
    private Label lblid;

    @FXML
    private Label lblmethod;

    @FXML
    private Label lblpayment;

    @FXML
    private Label lblstatus;

    @FXML
    private TableView<?> tbTable1;

    @FXML
    private TableColumn<?, ?> tbamount;

    @FXML
    private TableColumn<?, ?> tbdate;

    @FXML
    private TableColumn<?, ?> tbid;

    @FXML
    private TableColumn<?, ?> tbmethod;

    @FXML
    private TableColumn<?, ?> tbstatus;

    @FXML
    private TextField txtamount;

    @FXML
    private TextField txtdate;

    @FXML
    private TextField txtmethod;

    @FXML
    private TextField txtstatus;

    @FXML
    void GoTodeleteOnAction(ActionEvent event) {

    }

    @FXML
    void GoToreportOnAction(ActionEvent event) {

    }

    @FXML
    void GoToresertOnAction(ActionEvent event) {

    }

    @FXML
    void GoTosaveOnAction(ActionEvent event) {

    }

    @FXML
    void GoToupdateOnAction(ActionEvent event) {

    }

}