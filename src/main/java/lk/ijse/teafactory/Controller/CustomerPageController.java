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
import lk.ijse.teafactory.bo.custom.CustomerBO;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.CustomerDAO;
import lk.ijse.teafactory.dto.Customerdto;
import lk.ijse.teafactory.dto.Tm.CustomerTm;
import lk.ijse.teafactory.model.CustomerModel;

import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class  CustomerPageController implements Initializable {
    private final CustomerModel customermodel = new CustomerModel();
private final CustomerBO customerBO = BOFactory.getInstance().getBO(BOTypes.CUSTOMER);
    public Label lbllastname;
    public Label lblCustId;

    @FXML
    private AnchorPane ancpane1;

    @FXML
    private AnchorPane ancpane2;

    @FXML
    private ImageView image;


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
    private Label lblAddress;

    @FXML
    private Label lblContact;

    @FXML
    private Label lblDate;

    @FXML
    private Label lblId;

    @FXML
    private Label lblName;


    @FXML
    private TableView<CustomerTm> tbTable;

    @FXML
    private TableColumn<CustomerTm,String> tbaddress;

    @FXML
    private TableColumn<CustomerTm,String> tbcontact;

    @FXML
    private TableColumn<CustomerTm,Date> tbdate;

    @FXML
    private TableColumn<CustomerTm,String> tbid;

    @FXML
    private TableColumn<CustomerTm,String> tbfirstname;

    @FXML
    private TableColumn<CustomerTm,String> tblastname;

    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtContact;

    @FXML
    private TextField txtDate;

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtName;
    @FXML
    private TextField txtlastname;


    @FXML
    private ImageView txtimage;

    public void initialize(URL url, ResourceBundle resourceBundle) {

        LocalDate today = LocalDate.now();
        txtDate.setText(String.valueOf(today));
        //getNextId();
        tbid.setText("customerId");
        tbfirstname.setText("FirstName");
        tblastname.setText("LastName");
        tbaddress.setText("Address");
        tbcontact.setText("Contact");
        tbdate.setText("Date");

        tbid.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        tbfirstname.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        tblastname.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        tbcontact.setCellValueFactory(new PropertyValueFactory<>("contact"));
        tbaddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        tbdate.setCellValueFactory(new PropertyValueFactory<>("date"));

//        try {
////            loadNextId();
////            loadTableData();
//        } catch (Exception e) {
//            e.printStackTrace();
//            new Alert(Alert.AlertType.ERROR, "Fail to load data").show();


        //  }

        try {
            loadNextId();
            loadTableData();
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to load data..!"
            ).show();
        } catch (ClassNotFoundException e){
            new Alert(Alert.AlertType.ERROR, "Fail to load data..!"
            ).show();
        }


        tbTable.setOnMouseClicked(event -> {
            CustomerTm selected = tbTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                lblId.setText(selected.getCustomerId());
                txtName.setText(selected.getFirstName());
                txtlastname.setText(selected.getLastName());
                txtContact.setText(selected.getContact());
                txtAddress.setText(selected.getAddress());
                txtDate.setText(String.valueOf(selected.getDate()));

                btnupdate.setDisable(false);
                btndelete.setDisable(false);
                btnsave.setDisable(true);
            }
        });

    }

    @FXML
    void GoTodeleteOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,"Are you sure you want to delete this customer?",ButtonType.YES,ButtonType.NO);
        Optional<ButtonType> response = alert.showAndWait();

        if(response.isPresent() && response.get() == ButtonType.YES){
            try {
                String customerID = lblId.getText();
                boolean isDelete = customerBO.delete(customerID);
                if(isDelete){
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "customer delete successfully").show();
                }else {
                    new Alert(Alert.AlertType.ERROR, "customer delete failed").show();
                }
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, "Fail to delete customer").show();
                e.printStackTrace();

            }
        }

    }

    @FXML
    void GoToreportOnAction(ActionEvent event)  {


    }

    @FXML
    void GoTorresertOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        try {
            loadNextId();
        }catch (SQLException e){
            e.printStackTrace();
        }
        txtName.setText("");
        txtlastname.setText("");
        txtContact.setText("");
        txtAddress.setText("");
        txtDate.setText("");

        tbTable.getSelectionModel().clearSelection();



    }

    @FXML
    void GoTosaveOnAction(ActionEvent event) {
        String customerId = lblId.getText();
        String firstName = txtName.getText();
        String lastName = txtlastname.getText();
        String  contact = txtContact.getText();
        String address = txtAddress.getText();
        Date date = Date.valueOf(txtDate.getText());

        Customerdto customerdto = new Customerdto(customerId,firstName,lastName,contact,address,date);

        try {
            boolean isSave = customerBO.save(customerdto);
            if (isSave) {
                loadNextId();
                loadTableData();

                lblId.setText("");
                txtName.setText("");
                txtlastname.setText("");
                txtContact.setText("");
                txtAddress.setText("");
                txtDate.setText("");

                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "customer save successfully").show();
            }else {
                new Alert(Alert.AlertType.ERROR, "customer save failed").show();
            }
        }catch (SQLException | ClassNotFoundException e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to save customer").show();
        }

    }
    private void resetPage() throws SQLException, ClassNotFoundException {
        loadNextId();
        loadTableData();

        btndelete.setDisable(true);
        btnupdate.setDisable(true);
        btnsave.setDisable(false);

        lblId.setText("");
        txtName.setText("");
        txtlastname.setText("");
        txtContact.setText("");
        txtDate.setText("");



    }
    private void loadNextId() throws SQLException, ClassNotFoundException {
        String nextId = customerBO.getNextId();
        lblId.setText(nextId);
    }
    private void loadTableData() throws SQLException, ClassNotFoundException {
        ArrayList<Customerdto> customerDtoArrayList = (ArrayList<Customerdto>) customerBO.getAllCustomers();
        ObservableList<CustomerTm> list = FXCollections.observableArrayList();

        for(Customerdto customerDto : customerDtoArrayList){
            CustomerTm customerTM = new CustomerTm(
                    customerDto.getCustomerId(), customerDto.getFirstName(),customerDto.getLastName(),customerDto.getContact(),
                    customerDto.getAddress(), customerDto.getDate()
            );
            list.add(customerTM);
        }
        tbTable.setItems(list);


    }
    @FXML
    void GoToupdateOnAction(ActionEvent actionEvent) {
        String customerId = lblId.getText();

        String firstName = txtName.getText();
        String lastName = txtlastname.getText();
        String contact = txtContact.getText();
        String address = txtAddress.getText();
        Date date = Date.valueOf(txtDate.getText());

        Customerdto customerdto = new Customerdto(customerId, firstName, lastName, contact, address, date);

        try {
            boolean isUpdate = customerBO.update(customerdto);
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

}

