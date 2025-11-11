////package lk.ijse.teafactory.Controller;
////
////import javafx.collections.FXCollections;
////import javafx.collections.ObservableList;
////import javafx.event.ActionEvent;
////import javafx.fxml.FXML;
////import javafx.fxml.Initializable;
////import javafx.scene.control.*;
////import javafx.scene.control.cell.PropertyValueFactory;
////import javafx.scene.layout.AnchorPane;
////import lk.ijse.teafactory.dto.Salarydto;
////import lk.ijse.teafactory.dto.Tm.SalaryTm;
////import lk.ijse.teafactory.model.SalaryModel;
////
////import java.net.URL;
////import java.sql.SQLException;
////import java.util.ArrayList;
////import java.util.Optional;
////import java.util.ResourceBundle;
////
////public class SalaryPageController implements Initializable {
////
////    private final SalaryModel salarymodel = new SalaryModel();
////
////    @FXML
////    private TableView<SalaryTm> Table;
////
////    @FXML
////    private AnchorPane anchorpane;
////
////    @FXML
////    private Button btndalete;
////
////    @FXML
////    private Button btnreport;
////
////    @FXML
////    private Button btnresert;
////
////    @FXML
////    private Button btnsave;
////
////    @FXML
////    private Button btnupdate;
////
////    @FXML
////    private TableColumn<SalaryTm, String> colsalary;     // salaryId
////
////    @FXML
////    private TableColumn<SalaryTm, String> colemployee;   // employeeId
////
////    @FXML
////    private TableColumn<SalaryTm, Double> colbasic;
////
////    @FXML
////    private TableColumn<SalaryTm, Double> colbonuse;
////
////    @FXML
////    private TableColumn<SalaryTm, Double> coldeduction;
////
////    @FXML
////    private TableColumn<SalaryTm, Double> colpay;
////
////    @FXML
////    private Label lblid;
////
////    @FXML
////    private TextField txtEmployeeId;
////
////    @FXML
////    private TextField txtBasicSalary;
////
////    @FXML
////    private TextField txtBonuses;
////
////    @FXML
////    private TextField txtDeductions;
////
////    @FXML
////    private TextField txtNetPay;
////
////    @FXML
////    void GoTodeleteOnAction(ActionEvent event) {
////        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this salary?", ButtonType.YES, ButtonType.NO);
////        Optional<ButtonType> response = alert.showAndWait();
////
////        if (response.isPresent() && response.get() == ButtonType.YES) {
////            try {
////                String salaryId = lblid.getText();
////                boolean isDeleted = salarymodel.deleteSalary(salaryId);
////                if (isDeleted) {
////                    resetPage();
////                    new Alert(Alert.AlertType.INFORMATION, "Salary deleted successfully").show();
////                } else {
////                    new Alert(Alert.AlertType.ERROR, "Salary delete failed").show();
////                }
////            } catch (Exception e) {
////                new Alert(Alert.AlertType.ERROR, "Failed to delete salary").show();
////                e.printStackTrace();
////            }
////        }
////    }
////
////    @FXML
////    void GoToreportOnAction(ActionEvent event) {
////        // You can implement report generation logic here if needed
////    }
////
////    @FXML
////    void GoToresertOnAction(ActionEvent event) {
////        try {
////            resetPage();
////        } catch (SQLException e) {
////            e.printStackTrace();
////            new Alert(Alert.AlertType.ERROR, "Failed to reset form").show();
////        }
////    }
////
////    @FXML
////    void GoTosaveOnAction(ActionEvent event) {
////        try {
////            String salaryId = lblid.getText();
////            String employeeId = txtEmployeeId.getText();
////            double basic = Double.parseDouble(txtBasicSalary.getText());
////            double bonus = Double.parseDouble(txtBonuses.getText());
////            double deductions = Double.parseDouble(txtDeductions.getText());
////            double netPay = basic + bonus - deductions;
////
////            Salarydto dto = new Salarydto(salaryId, employeeId, basic, bonus, deductions, netPay);
////
////            boolean isSaved = salarymodel.saveSalary(dto);
////            if (isSaved) {
////                resetPage();
////                new Alert(Alert.AlertType.INFORMATION, "Salary saved successfully").show();
////            } else {
////                new Alert(Alert.AlertType.ERROR, "Salary save failed").show();
////            }
////        } catch (Exception e) {
////            new Alert(Alert.AlertType.ERROR, "Failed to save salary").show();
////            e.printStackTrace();
////        }
////    }
////
////    @FXML
////    void GoToupdateOnAction(ActionEvent event) {
////        try {
////            String salaryId = lblid.getText();
////            String employeeId = txtEmployeeId.getText();
////            double basic = Double.parseDouble(txtBasicSalary.getText());
////            double bonus = Double.parseDouble(txtBonuses.getText());
////            double deductions = Double.parseDouble(txtDeductions.getText());
////            double netPay = basic + bonus - deductions;
////
////            Salarydto dto = new Salarydto(salaryId, employeeId, basic, bonus, deductions, netPay);
////
////            boolean isUpdated = salarymodel.updateSalary(dto);
////            if (isUpdated) {
////                resetPage();
////                new Alert(Alert.AlertType.INFORMATION, "Salary updated successfully").show();
////            } else {
////                new Alert(Alert.AlertType.ERROR, "Salary update failed").show();
////            }
////        } catch (Exception e) {
////            new Alert(Alert.AlertType.ERROR, "Failed to update salary").show();
////            e.printStackTrace();
////        }
////    }
////
////    private void resetPage() throws SQLException {
////        loadNextId();
////        loadTableData();
////
////        btnsave.setDisable(false);
////        btnupdate.setDisable(true);
////        btndalete.setDisable(true);
////
////        lblid.setText("");
////        txtEmployeeId.setText("");
////        txtBasicSalary.setText("");
////        txtBonuses.setText("");
////        txtDeductions.setText("");
////        txtNetPay.setText("");
////    }
////
////    private void loadTableData() throws SQLException {
////        ArrayList<Salarydto> list = salarymodel.getAllSalaries();
////        ObservableList<SalaryTm> obList = FXCollections.observableArrayList();
////
////        for (Salarydto dto : list) {
////            obList.add(new SalaryTm(
////                    dto.getSalaryId(),
////                    dto.getEmployeeId(),
////                    dto.getBasicSalary(),
////                    dto.getBonuses(),
////                    dto.getDeductions(),
////                    dto.getNet_Pay()
////            ));
////        }
////        Table.setItems(obList);
////    }
////
////    private void loadNextId() throws SQLException {
////        String nextId = salarymodel.getNextId();
////        lblid.setText(nextId);
////    }
////
////    @Override
////    public void initialize(URL url, ResourceBundle resourceBundle) {
////        colsalary.setText("Salary ID");
////        colemployee.setText("Employee ID");
////        colbasic.setText("Basic Salary");
////        colbonuse.setText("Bonuses");
////        coldeduction.setText("Deductions");
////        colpay.setText("Net Pay");
////
////        colsalary.setCellValueFactory(new PropertyValueFactory<>("salaryId"));
////        colemployee.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
////        colbasic.setCellValueFactory(new PropertyValueFactory<>("basicSalary"));
////        colbonuse.setCellValueFactory(new PropertyValueFactory<>("bonuses"));
////        coldeduction.setCellValueFactory(new PropertyValueFactory<>("deductions"));
////        colpay.setCellValueFactory(new PropertyValueFactory<>("netPay"));
////
////        try {
////            resetPage();
////        } catch (SQLException e) {
////            e.printStackTrace();
////            new Alert(Alert.AlertType.ERROR, "Fail to load data..!").show();
////        }
////
////        Table.setOnMouseClicked(event -> {
////            SalaryTm selected = Table.getSelectionModel().getSelectedItem();
////            if (selected != null) {
////                lblid.setText(selected.getSalaryId());
////                txtEmployeeId.setText(selected.getEmployeeId());
////                txtBasicSalary.setText(String.valueOf(selected.getBasicSalary()));
////                txtBonuses.setText(String.valueOf(selected.getBonuses()));
////                txtDeductions.setText(String.valueOf(selected.getDeductions()));
////                txtNetPay.setText(String.valueOf(selected.getNet_Pay()));
////
////                btnupdate.setDisable(false);
////                btndalete.setDisable(false);
////                btnsave.setDisable(true);
////            }
////        });
////    }
////}
//package lk.ijse.teafactory.Controller;
//
//import javafx.collections.FXCollections;
//import javafx.collections.ObservableList;
//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.fxml.Initializable;
//import javafx.scene.control.*;
//import javafx.scene.control.cell.PropertyValueFactory;
//import javafx.scene.layout.AnchorPane;
//import lk.ijse.teafactory.dto.Salarydto;
//import lk.ijse.teafactory.dto.Tm.SalaryTm;
//import lk.ijse.teafactory.model.SalaryModel;
//
//import java.net.URL;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.Optional;
//import java.util.ResourceBundle;
//
//public class SalaryPageController implements Initializable {
//
//    private final SalaryModel salarymodel = new SalaryModel();
//
//    @FXML
//    private TableView<SalaryTm> Table;
//
//    @FXML
//    private AnchorPane anchorpane;
//
//    @FXML
//    private Button btndalete;
//
//    @FXML
//    private Button btnreport;
//
//    @FXML
//    private Button btnresert;
//
//    @FXML
//    private Button btnsave;
//
//    @FXML
//    private Button btnupdate;
//
//    @FXML
//    private TableColumn<SalaryTm, String> colsalary;     // salaryId
//
//    @FXML
//    private TableColumn<SalaryTm, String> colemployee;   // employeeId
//
//    @FXML
//    private TableColumn<SalaryTm, Double> colbasic;
//
//    @FXML
//    private TableColumn<SalaryTm, Double> colbonuse;
//
//    @FXML
//    private TableColumn<SalaryTm, Double> coldeduction;
//
//    @FXML
//    private TableColumn<SalaryTm, Double> colpay;
//
//    @FXML
//    private Label lblid;
//
//    @FXML
//    private TextField txtEmployeeId;
//
//    @FXML
//    private TextField txtBasicSalary;
//
//    @FXML
//    private TextField txtBonuses;
//
//    @FXML
//    private TextField txtDeductions;
//
//    @FXML
//    private TextField txtNetPay;
//
//    @FXML
//    void GoTodeleteOnAction(ActionEvent event) {
//        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this salary?", ButtonType.YES, ButtonType.NO);
//        Optional<ButtonType> response = alert.showAndWait();
//
//        if (response.isPresent() && response.get() == ButtonType.YES) {
//            try {
//                String salaryId = lblid.getText();
//                if (salaryId == null || salaryId.isEmpty()) {
//                    new Alert(Alert.AlertType.WARNING, "No salary selected to delete.").show();
//                    return;
//                }
//                boolean isDeleted = salarymodel.deleteSalary(salaryId);
//                if (isDeleted) {
//                    resetPage();
//                    new Alert(Alert.AlertType.INFORMATION, "Salary deleted successfully").show();
//                } else {
//                    new Alert(Alert.AlertType.ERROR, "Salary delete failed").show();
//                }
//            } catch (Exception e) {
//                new Alert(Alert.AlertType.ERROR, "Failed to delete salary").show();
//                e.printStackTrace();
//            }
//        }
//    }
//
//    @FXML
//    void GoToreportOnAction(ActionEvent event) {
//        // Report logic (if any)
//    }
//
//    @FXML
//    void GoToresertOnAction(ActionEvent event) {
//        try {
//            resetPage();
//        } catch (SQLException e) {
//            e.printStackTrace();
//            new Alert(Alert.AlertType.ERROR, "Failed to reset form").show();
//        }
//    }
//
//    @FXML
//    void GoTosaveOnAction(ActionEvent event) {
//        try {
//            String salaryId = lblid.getText();
//            if (salaryId == null || salaryId.isEmpty()) {
//                new Alert(Alert.AlertType.WARNING, "Salary ID is missing. Cannot save.").show();
//                return;
//            }
//
//            String employeeId = txtEmployeeId.getText();
//            double basic = Double.parseDouble(txtBasicSalary.getText());
//            double bonus = Double.parseDouble(txtBonuses.getText());
//            double deductions = Double.parseDouble(txtDeductions.getText());
//            double netPay = basic + bonus - deductions;
//
//            Salarydto dto = new Salarydto(salaryId, employeeId, basic, bonus, deductions, netPay);
//
//            boolean isSaved = salarymodel.saveSalary(dto);
//            if (isSaved) {
//                resetPage();
//                new Alert(Alert.AlertType.INFORMATION, "Salary saved successfully").show();
//            } else {
//                new Alert(Alert.AlertType.ERROR, "Salary save failed").show();
//            }
//        } catch (NumberFormatException nfe) {
//            new Alert(Alert.AlertType.ERROR, "Please enter valid numeric values for salary fields.").show();
//        } catch (Exception e) {
//            new Alert(Alert.AlertType.ERROR, "Failed to save salary").show();
//            e.printStackTrace();
//        }
//    }
//
//    @FXML
//    void GoToupdateOnAction(ActionEvent event) {
//        try {
//            String salaryId = lblid.getText();
//            if (salaryId == null || salaryId.isEmpty()) {
//                new Alert(Alert.AlertType.WARNING, "Select a salary record to update.").show();
//                return;
//            }
//
//            String employeeId = txtEmployeeId.getText();
//            double basic = Double.parseDouble(txtBasicSalary.getText());
//            double bonus = Double.parseDouble(txtBonuses.getText());
//            double deductions = Double.parseDouble(txtDeductions.getText());
//            double netPay = basic + bonus - deductions;
//
//            Salarydto dto = new Salarydto(salaryId, employeeId, basic, bonus, deductions, netPay);
//
//            boolean isUpdated = salarymodel.updateSalary(dto);
//            if (isUpdated) {
//                resetPage();
//                new Alert(Alert.AlertType.INFORMATION, "Salary updated successfully").show();
//            } else {
//                new Alert(Alert.AlertType.ERROR, "Salary update failed").show();
//            }
//        } catch (NumberFormatException nfe) {
//            new Alert(Alert.AlertType.ERROR, "Please enter valid numeric values for salary fields.").show();
//        } catch (Exception e) {
//            new Alert(Alert.AlertType.ERROR, "Failed to update salary").show();
//            e.printStackTrace();
//        }
//    }
//
//    private void resetPage() throws SQLException {
//        // Generate and set next salary ID FIRST
//        String nextId = salarymodel.getNextId();
//        lblid.setText(nextId);
//
//        // Clear input fields
//        txtEmployeeId.clear();
//        txtBasicSalary.clear();
//        txtBonuses.clear();
//        txtDeductions.clear();
//        txtNetPay.clear();
//
//        // Reload table data
//        loadTableData();
//
//        // Reset buttons
//        btnsave.setDisable(false);
//        btnupdate.setDisable(true);
//        btndalete.setDisable(true);
//    }
//
//    private void loadTableData() throws SQLException {
//        ArrayList<Salarydto> list = salarymodel.getAllSalaries();
//        ObservableList<SalaryTm> obList = FXCollections.observableArrayList();
//
//        for (Salarydto dto : list) {
//            obList.add(new SalaryTm(
//                    dto.getSalaryId(),
//                    dto.getEmployeeId(),
//                    dto.getBasicSalary(),
//                    dto.getBonuses(),
//                    dto.getDeductions(),
//                    dto.getNet_Pay()
//            ));
//        }
//        Table.setItems(obList);
//    }
//
//    @Override
//    public void initialize(URL url, ResourceBundle resourceBundle) {
//        colsalary.setText("Salary ID");
//        colemployee.setText("Employee ID");
//        colbasic.setText("Basic Salary");
//        colbonuse.setText("Bonuses");
//        coldeduction.setText("Deductions");
//        colpay.setText("Net Pay");
//
//        colsalary.setCellValueFactory(new PropertyValueFactory<>("salaryId"));
//        colemployee.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
//        colbasic.setCellValueFactory(new PropertyValueFactory<>("basicSalary"));
//        colbonuse.setCellValueFactory(new PropertyValueFactory<>("bonuses"));
//        coldeduction.setCellValueFactory(new PropertyValueFactory<>("deductions"));
//        colpay.setCellValueFactory(new PropertyValueFactory<>("netPay"));
//
//        try {
//            resetPage();
//        } catch (SQLException e) {
//            e.printStackTrace();
//            new Alert(Alert.AlertType.ERROR, "Fail to load data..!").show();
//        }
//
//        Table.setOnMouseClicked(event -> {
//            SalaryTm selected = Table.getSelectionModel().getSelectedItem();
//            if (selected != null) {
//                lblid.setText(selected.getSalaryId());
//                txtEmployeeId.setText(selected.getEmployeeId());
//                txtBasicSalary.setText(String.valueOf(selected.getBasicSalary()));
//                txtBonuses.setText(String.valueOf(selected.getBonuses()));
//                txtDeductions.setText(String.valueOf(selected.getDeductions()));
//                txtNetPay.setText(String.valueOf(selected.getNet_Pay()));
//
//                btnupdate.setDisable(false);
//                btndalete.setDisable(false);
//                btnsave.setDisable(true);
//            }
//        });
//    }
//}
package lk.ijse.teafactory.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import lk.ijse.teafactory.dto.Salarydto;
import lk.ijse.teafactory.dto.Tm.SalaryTm;
import lk.ijse.teafactory.model.SalaryModel;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class SalaryPageController implements Initializable {

    private final SalaryModel salaryModel = new SalaryModel();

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
                boolean isDeleted = salaryModel.deleteSalary(salaryId);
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
        // Implement report generation if you want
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

            boolean isSaved = salaryModel.saveSalary(dto);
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

            boolean isUpdated = salaryModel.updateSalary(dto);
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

//    private void resetPage() throws SQLException {
//        loadNextId();
//        loadTableData();
//
//        btnsave.setDisable(false);
//        btnupdate.setDisable(true);
//        btndalete.setDisable(true);
//
//        lblid.setText("");
//        txtEmployeeId.setText("");
//        txtBasicSalary.setText("");
//        txtBonuses.setText("");
//        txtDeductions.setText("");
//        txtNetPay.setText("");
//        paymentDatePicker.setValue(null);
//    }
private void resetPage() throws SQLException {
    loadNextId(); // Set lblid to next available ID
    loadTableData();

    btnsave.setDisable(false);
    btnupdate.setDisable(true);
    btndalete.setDisable(true);

    // DO NOT clear lblid here
    txtEmployeeId.setText("");
    txtBasicSalary.setText("");
    txtBonuses.setText("");
    txtDeductions.setText("");
    txtNetPay.setText("");
    paymentDatePicker.setValue(null);
}

    private void loadTableData() throws SQLException {
        ArrayList<Salarydto> list = salaryModel.getAllSalaries();
        ObservableList<SalaryTm> obList = FXCollections.observableArrayList();

        for (Salarydto dto : list) {
            obList.add(new SalaryTm(
                    dto.getSalaryId(),
                    dto.getEmployeeId(),
                    dto.getBasicSalary(),
                    dto.getBonuses(),
                    dto.getDeductions(),
                    dto.getNetPay(),
                    dto.getPaymentDate()
            ));
        }
        Table.setItems(obList);
    }

    private void loadNextId() throws SQLException {
        String nextId = salaryModel.getNextId();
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
