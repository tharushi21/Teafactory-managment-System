package lk.ijse.teafactory.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import lk.ijse.teafactory.bo.BOFactory;
import lk.ijse.teafactory.bo.BOTypes;
import lk.ijse.teafactory.bo.custom.SalaryBO;
import lk.ijse.teafactory.dto.Salarydto;
import lk.ijse.teafactory.dto.Tm.SalaryTm;
//import lk.ijse.teafactory.model.SalaryModel;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class SalaryPageController implements Initializable {

//    private final SalaryModel salaryModel = new SalaryModel();
    private final SalaryBO salaryBO = BOFactory.getInstance().getBO(BOTypes.SALARY);

    @FXML
    private TableView<SalaryTm> Table;

    @FXML
    private AnchorPane anchorpane;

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
    private TableColumn<SalaryTm, String> colsalary;     // salaryId

    @FXML
    private TableColumn<SalaryTm, String> colemployee;   // employeeId

    @FXML
    private TableColumn<SalaryTm, Double> colbasic;

    @FXML
    private TableColumn<SalaryTm, Double> colbonuse;

    @FXML
    private TableColumn<SalaryTm, Double> coldeduction;

    @FXML
    private TableColumn<SalaryTm, Double> colpay;

    @FXML
    private TableColumn<SalaryTm, LocalDate> coldate;

    @FXML
    private Label lblid;

    @FXML
    private TextField txtEmployeeId;

    @FXML
    private TextField txtBasicSalary;

    @FXML
    private TextField txtBonuses;

    @FXML
    private TextField txtDeductions;

    @FXML
    private TextField txtNetPay;

    @FXML
    private DatePicker paymentDatePicker;

    @FXML
    void GoTodeleteOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this salary?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> response = alert.showAndWait();

        if (response.isPresent() && response.get() == ButtonType.YES) {
            try {
                String salaryId = lblid.getText();
                boolean isDeleted = salaryBO.delete(salaryId);
                if (isDeleted) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Salary deleted successfully").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Salary delete failed").show();
                }
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, "Failed to delete salary").show();
                e.printStackTrace();
            }
        }
    }

    @FXML
    void GoToreportOnAction(ActionEvent event) {
        // Future report generation logic here
    }

    @FXML
    void GoToresertOnAction(ActionEvent event) {
        try {
            resetPage();
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to reset form").show();
        }
    }

    @FXML
    void GoTosaveOnAction(ActionEvent event) {
        try {
            String salaryId = lblid.getText();
            String employeeId = txtEmployeeId.getText();
            double basic = Double.parseDouble(txtBasicSalary.getText());
            double bonus = Double.parseDouble(txtBonuses.getText());
            double deductions = Double.parseDouble(txtDeductions.getText());
            double netPay = basic + bonus - deductions;
            LocalDate paymentDate = paymentDatePicker.getValue();

            if (paymentDate == null) {
                new Alert(Alert.AlertType.ERROR, "Please select a payment date").show();
                return;
            }

            Salarydto dto = new Salarydto(salaryId, employeeId, basic, bonus, deductions, netPay, paymentDate);

            boolean isSaved = salaryBO.save(dto);
            if (isSaved) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Salary saved successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Salary save failed").show();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Failed to save salary").show();
            e.printStackTrace();
        }
    }

    @FXML
    void GoToupdateOnAction(ActionEvent event) {
        try {
            String salaryId = lblid.getText();
            String employeeId = txtEmployeeId.getText();
            double basic = Double.parseDouble(txtBasicSalary.getText());
            double bonus = Double.parseDouble(txtBonuses.getText());
            double deductions = Double.parseDouble(txtDeductions.getText());
            double netPay = basic + bonus - deductions;
            LocalDate paymentDate = paymentDatePicker.getValue();

            if (paymentDate == null) {
                new Alert(Alert.AlertType.ERROR, "Please select a payment date").show();
                return;
            }

            Salarydto dto = new Salarydto(salaryId, employeeId, basic, bonus, deductions, netPay, paymentDate);

            boolean isUpdated =salaryBO.update(dto);
            if (isUpdated) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Salary updated successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Salary update failed").show();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Failed to update salary").show();
            e.printStackTrace();
        }
    }

    private void resetPage() throws SQLException {
        loadNextId();
        loadTableData();

        btnsave.setDisable(false);
        btnupdate.setDisable(true);
        btndalete.setDisable(true);

        txtEmployeeId.setText("");
        txtBasicSalary.setText("");
        txtBonuses.setText("");
        txtDeductions.setText("");
        txtNetPay.setText("");
        paymentDatePicker.setValue(null);
    }

    private void loadTableData() throws SQLException {
        ArrayList<Salarydto> list = salaryBO.getAllSalaries();
        ObservableList<SalaryTm> obList = FXCollections.observableArrayList();

        for (Salarydto dto : list) {
            obList.add(new SalaryTm(
                    dto.getSalaryId(),
                    dto.getEmployeeId(),
                    dto.getBasicSalary(),
                    dto.getBonuses(),
                    dto.getDeductions(),
                    dto.getNetPay(),
                    dto.getPaymentDate() // ✅ now matches new SalaryTm constructor
            ));
        }
        Table.setItems(obList);
    }

    private void loadNextId() throws SQLException {
        String nextId = salaryBO.getNextId();
        lblid.setText(nextId);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colsalary.setCellValueFactory(new PropertyValueFactory<>("salaryId"));
        colemployee.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colbasic.setCellValueFactory(new PropertyValueFactory<>("basicSalary"));
        colbonuse.setCellValueFactory(new PropertyValueFactory<>("bonuses"));
        coldeduction.setCellValueFactory(new PropertyValueFactory<>("deductions"));
        colpay.setCellValueFactory(new PropertyValueFactory<>("netPay"));
        coldate.setCellValueFactory(new PropertyValueFactory<>("paymentDate"));

        try {
            resetPage();
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to load data..!").show();
        }

        Table.setOnMouseClicked(event -> {
            SalaryTm selected = Table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                lblid.setText(selected.getSalaryId());
                txtEmployeeId.setText(selected.getEmployeeId());
                txtBasicSalary.setText(String.valueOf(selected.getBasicSalary()));
                txtBonuses.setText(String.valueOf(selected.getBonuses()));
                txtDeductions.setText(String.valueOf(selected.getDeductions()));
                txtNetPay.setText(String.valueOf(selected.getNetPay()));
                paymentDatePicker.setValue(selected.getPaymentDate());

                btnupdate.setDisable(false);
                btndalete.setDisable(false);
                btnsave.setDisable(true);
            }
        });
    }
}
