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
import lk.ijse.teafactory.bo.custom.CashierBO;
import lk.ijse.teafactory.dto.Cashierdto;
import lk.ijse.teafactory.dto.Tm.CashierTm;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class CashierPageController implements Initializable {
  private final CashierBO cashierBO = BOFactory.getInstance().getBO(BOTypes.CASHIER);
  @FXML
  private AnchorPane AnchorPane;

  @FXML
  private ImageView anc;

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
  private Label lblcash;

  @FXML
  private Label lblcashier;

  @FXML
  private Label lblcontact;

  @FXML
  private Label lblid;

  @FXML
  private Label lblname;

  @FXML
  private Label lblshift;

  @FXML
  private TableView<CashierTm> tbTable1;

  @FXML
  private TableColumn<CashierTm,String> tbcash;

  @FXML
  private TableColumn<CashierTm,String> tbcontact;

  @FXML
  private TableColumn<CashierTm,String> tbid;

  @FXML
  private TableColumn<CashierTm,String> tbname;

  @FXML
  private TableColumn<CashierTm,String> tbshift;

  @FXML
  private TextField txtcash;

  @FXML
  private TextField txtcontact;

  @FXML
  private TextField txtname;

  @FXML
  private TextField txtshift;

  @FXML
  void GoTodeleteOnAction(ActionEvent event) {
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION,"Are you sure you want to delete this cashier?",ButtonType.YES,ButtonType.NO);
    Optional<ButtonType> response = alert.showAndWait();

    if(response.isPresent() && response.get() == ButtonType.YES) {
      try {
        String cashierid = lblcashier.getText();
        boolean isDelete = cashierBO.delete(cashierid);
        if (isDelete) {
          resetPage();
          new Alert(Alert.AlertType.INFORMATION, "cashier delete successfully").show();
        } else {
          new Alert(Alert.AlertType.ERROR, "cashier delete failed").show();
        }
      } catch (Exception e) {
        new Alert(Alert.AlertType.ERROR, "Fail to delete cashier").show();
        e.printStackTrace();

      }
    }

  }

  private void resetPage() throws SQLException, ClassNotFoundException {
    loadNextId();
    loadTableData();

    btndalete.setDisable(true);
    btnupdate.setDisable(true);
    btnsave.setDisable(false);

    lblcashier.setText("");
    txtname.setText("");
    txtcontact.setText("");
    txtshift.setText("");
    txtcash.setText("");
  }

  @FXML
  void GoToreportOnAction(ActionEvent event) {

  }

  @FXML
  void GoToresertOnAction(ActionEvent event) {
    try {
      loadNextId();
    }catch (SQLException e){
      e.printStackTrace();
    }
    txtname.setText("");
    txtcontact.setText("");
    txtshift.setText("");
    txtcash.setText("");

    tbTable1.getSelectionModel().clearSelection();


  }

  @FXML
  void GoTosaveOnAction(ActionEvent event) {
    String cashier_id = lblcashier.getText();
    String name = txtname.getText();
    String phone_number = txtcontact.getText();
    String shift = txtshift.getText();
    double cash_handled = Double.parseDouble(txtcash.getText());

    Cashierdto cashierdto = new Cashierdto(cashier_id, name, phone_number, shift, cash_handled);

    try {
      boolean isSave = cashierBO.save(cashierdto);
      if (isSave) {
        loadNextId();
        loadTableData();

        lblcashier.setText("");
        txtname.setText("");
        txtcontact.setText("");
        txtshift.setText("");
        txtcash.setText("");

        resetPage();
        new Alert(Alert.AlertType.INFORMATION, "cashier save successfully").show();
      } else {
        new Alert(Alert.AlertType.ERROR, "cashier save failed").show();
      }
    } catch (SQLException | ClassNotFoundException e) {
      e.printStackTrace();
      new Alert(Alert.AlertType.ERROR, "Fail to save cashier").show();
    }
  }

  @FXML
  void GoToupdateOnAction(ActionEvent event) {
    String cashier_id = lblcashier.getText();
    String name= txtname.getText();
    String phone_number= txtcontact.getText();
    String  shift = txtshift.getText();
    double cash_handled = Double.parseDouble(txtcash.getText());

    Cashierdto cashierdto = new Cashierdto(cashier_id,name,phone_number,shift,cash_handled);

    try {
      boolean isUpdate =cashierBO.update(cashierdto);
      if (isUpdate) {
//                loadNextId();
//                loadTableData();
        resetPage();
        new Alert(Alert.AlertType.INFORMATION, "customer updated successfully").show();
      } else {
        new Alert(Alert.AlertType.ERROR, "customer update failed").show();
      }
    } catch (SQLException | ClassNotFoundException e) {
      e.printStackTrace();
      new Alert(Alert.AlertType.ERROR, "Fail to update customer").show();
    }
  }



  @Override
  public void initialize(URL url, ResourceBundle resourceBundle) {
    tbid.setText("cashierId");
    tbname.setText("name");
    tbcontact.setText("phone_number");
    tbshift.setText("shift");
    tbcash.setText("cash_handled");

    tbid.setCellValueFactory(new PropertyValueFactory<>("cashierId"));
    tbname.setCellValueFactory(new PropertyValueFactory<>("name"));
    tbcontact.setCellValueFactory(new PropertyValueFactory<>("phone_number"));
    tbshift.setCellValueFactory(new PropertyValueFactory<>("shift"));
    tbcash.setCellValueFactory(new PropertyValueFactory<>("cash_handled"));

    try {
      loadNextId();
      loadTableData();
    } catch (SQLException e) {
      e.printStackTrace();
      new Alert(Alert.AlertType.ERROR, "Fail to load data..!"
      ).show();
    } catch (ClassNotFoundException e) {
      new Alert(Alert.AlertType.ERROR, "Fail to load data..!"
      ).show();
    }



    tbTable1.setOnMouseClicked(event -> {
      CashierTm selected = tbTable1.getSelectionModel().getSelectedItem();
      if (selected != null) {
        lblcashier.setText(String.valueOf(selected.getCashierId()));
        txtname.setText(selected.getName());
        txtcontact.setText(selected.getPhone_number());
        txtshift.setText(selected.getShift());
        txtcash.setText(String.valueOf(selected.getCash_handled()));

        btnupdate.setDisable(false);
        btndalete.setDisable(false);
        btnsave.setDisable(true);
      }
    });


  }

  private void loadTableData() throws SQLException, ClassNotFoundException {
    ArrayList<Cashierdto> customerDtoArrayList = cashierBO.getAllCashiers();
    ObservableList<CashierTm> list = FXCollections.observableArrayList();

    for(Cashierdto cashierdto : customerDtoArrayList){
      CashierTm cashierTm = new CashierTm(
              cashierdto.getCashierId(), cashierdto.getName(),cashierdto.getPhone_number(),cashierdto.getShift(),
              cashierdto.getCash_handled()
      );
      list.add(cashierTm);
    }
    tbTable1.setItems(list);

  }

  private void loadNextId() throws SQLException {
    String nextId = cashierBO.getNextId();
    lblcashier.setText(nextId);
  }
}
