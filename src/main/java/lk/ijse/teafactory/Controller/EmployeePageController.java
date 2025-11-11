package lk.ijse.teafactory.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import lk.ijse.teafactory.dto.Empolyeedto;
import lk.ijse.teafactory.dto.Tm.EmployeeTm;
import lk.ijse.teafactory.model.EmployeeModel;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class EmployeePageController implements Initializable {
    private final EmployeeModel empolyeemodel = new EmployeeModel();

    @FXML
    private TableView<EmployeeTm> Table;

    @FXML
    private AnchorPane anchorpane;

    @FXML
    private Button btndalete, btnreport, btnresert, btnsave, btnupdate;

    @FXML
    private TableColumn<EmployeeTm, String> colcontact, colemail, colid, colname, colrole, colsalary;

    @FXML
    private Label lblcontact, lblemail, lblemployee, lblid, lblname, lblrole, lblsalary;

    @FXML
    private TextField txtcontact, txtemail, txtname, txtrole, txtsalary;

    @FXML
    void GoTodeleteOnAction(ActionEvent event) {
        // Confirm dialog එකක් පෙන්වන්න
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete this employee?",
                ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> response = alert.showAndWait();

        if (response.isPresent() && response.get() == ButtonType.YES) {
            try {
                String employeeId = lblemployee.getText();  // Delete කරන්න ඕන ID එක

                if (employeeId == null || employeeId.trim().isEmpty()) {
                    new Alert(Alert.AlertType.ERROR, "No Employee selected to delete!").show();
                    return;
                }

                boolean isDeleted = empolyeemodel.deleteEmployee(employeeId);

                if (isDeleted) {
                    resetPage();  // UI refresh කරන්න, table update වීමට
                    new Alert(Alert.AlertType.INFORMATION, "Employee deleted successfully").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Failed to delete employee").show();
                }
            } catch (SQLException e) {
                new Alert(Alert.AlertType.ERROR, "Error occurred while deleting employee").show();
                e.printStackTrace();
            }
        }
    }

    private void resetPage() throws SQLException {
        loadNextId();
        loadTableData();

        btndalete.setDisable(true);
        btnupdate.setDisable(true);
        btnsave.setDisable(false);

        lblemployee.setText("");
        txtname.setText("");
        txtrole.setText("");
        txtemail.setText("");
        txtcontact.setText("");
        txtsalary.setText("");
    }

    @FXML
    void GoToreportOnAction(ActionEvent event) {

    }

    @FXML
    void GoToresertOnAction(ActionEvent event) {
        try {
            loadNextId();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        txtname.setText("");
        txtrole.setText("");
        txtemail.setText("");
        txtcontact.setText("");
        txtsalary.setText("");

        Table.getSelectionModel().clearSelection();
    }

    private void loadNextId() throws SQLException {
        String nextId = empolyeemodel.getNextId();
        lblemployee.setText(nextId);
    }

    @FXML
    void GoTosaveOnAction(ActionEvent event) {
        try {
            String employeeId = lblemployee.getText();
            String name = txtname.getText();
            String role = txtrole.getText();
            String email = txtemail.getText();
            String phoneNumber = txtcontact.getText();
            Double salary = Double.parseDouble(txtsalary.getText());

            Empolyeedto empolyeedto = new Empolyeedto(employeeId, name, role, email, phoneNumber, salary);

            boolean isSave = empolyeemodel.saveEmployee(empolyeedto);
            if (isSave) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Employee saved successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Employee save failed").show();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to save employee").show();
        }
    }

    private void loadTableData() throws SQLException {
        ArrayList<Empolyeedto> employeeDtoArrayList = empolyeemodel.getAllEmployees();
        ObservableList<EmployeeTm> list = FXCollections.observableArrayList();

        for (Empolyeedto dto : employeeDtoArrayList) {
            EmployeeTm tm = new EmployeeTm(
                    dto.getEmployeeID(),
                    dto.getName(),
                    dto.getRole(),
                    dto.getEmail(),
                    dto.getPhone_number(),
                    dto.getSalary()
            );
            list.add(tm);
        }

        Table.setItems(list);
    }

    @FXML
    void GoToupdateOnAction(ActionEvent event) {
        String employeeId = lblemployee.getText();
        String name = txtname.getText();
        String role = txtrole.getText();
        String email = txtemail.getText();
        String phoneNumber = txtcontact.getText();
        Double salary = Double.valueOf(txtsalary.getText());

        Empolyeedto employeedto = new Empolyeedto(employeeId, name, role, email, phoneNumber, salary);

        try {
            boolean isUpdate = empolyeemodel.updateEmployee(employeedto);
            if (isUpdate) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Employee updated successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Employee update failed").show();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to update employee").show();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

            colid.setCellValueFactory(new PropertyValueFactory<>("EmployeeID"));
            colname.setCellValueFactory(new PropertyValueFactory<>("name"));
            colrole.setCellValueFactory(new PropertyValueFactory<>("Role"));
            colemail.setCellValueFactory(new PropertyValueFactory<>("Email"));
            colcontact.setCellValueFactory(new PropertyValueFactory<>("phone_number"));
            colsalary.setCellValueFactory(new PropertyValueFactory<>("Salary"));

            try {
            loadNextId();
            loadTableData();
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to load data..!").show();
        }

        Table.setOnMouseClicked(event -> {
            EmployeeTm selected = Table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                lblemployee.setText(selected.getEmployeeID());
                txtname.setText(selected.getName());
                txtrole.setText(selected.getRole());
                txtemail.setText(selected.getEmail());
                txtcontact.setText(selected.getPhone_number());
                txtsalary.setText(String.valueOf(selected.getSalary()));

                btnupdate.setDisable(false);
                btndalete.setDisable(false);
                btnsave.setDisable(true);
            }
        });
    }

}
