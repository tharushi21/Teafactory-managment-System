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
import lk.ijse.teafactory.bo.custom.AttendanceBO;
import lk.ijse.teafactory.bo.custom.CustomerBO;
import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.dto.Tm.AttendanceTm;
//import lk.ijse.teafactory.model.AttendanceModel;

import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class AttendancePageController implements Initializable {

//    private final AttendanceModel attendancemodel = new AttendanceModel();
    //private final CustomerBO customerBO = BOFactory.getInstance().getBO(BOTypes.CUSTOMER);
    private final AttendanceBO attendanceBO = BOFactory.getInstance().getBO(BOTypes.ATTENDANCE);


    @FXML
    private AnchorPane ancpane2;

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
    private Label lblatid;

    @FXML
    private TableColumn<AttendanceTm,String> tbattendanceid;

    @FXML
    private TableColumn<AttendanceTm, Date> tbdate;

    @FXML
    private TableColumn<AttendanceTm,String> tbemployeeid;

    @FXML
    private TableColumn<AttendanceTm, Time> tbintime;

    @FXML
    private TableColumn<AttendanceTm,Time> tbouttime;

    @FXML
    private TableColumn<AttendanceTm,Double> tbpay;

    @FXML
    private TableColumn<AttendanceTm,String> tbstatus;

    @FXML
    private TableView<AttendanceTm> tbtable;

    @FXML
    private ComboBox<String> cmbStatus;

    @FXML
    private TextField txdate;

    @FXML
    private TextField txtemployeeid;

    @FXML
    private TextField txtintime;

    @FXML
    private TextField txtouttime;

    @FXML
    private TextField txtpay;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Set ComboBox options
        cmbStatus.getItems().addAll("Present", "Absent", "Late");

        // Setup table columns with matching property names from AttendanceTm class
        tbattendanceid.setCellValueFactory(new PropertyValueFactory<>("attendanceID"));
        tbemployeeid.setCellValueFactory(new PropertyValueFactory<>("employeeID"));
        tbdate.setCellValueFactory(new PropertyValueFactory<>("date"));
        tbpay.setCellValueFactory(new PropertyValueFactory<>("overtime_pay"));
        tbintime.setCellValueFactory(new PropertyValueFactory<>("checkInTime"));
        tbouttime.setCellValueFactory(new PropertyValueFactory<>("checkOutTime"));
        tbstatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        try {
            loadNextId();
            try {
                loadTableData();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail to load data..!").show();
        }

        // On table row click: populate form fields
        tbtable.setOnMouseClicked(event -> {
            AttendanceTm selected = tbtable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                lblatid.setText(selected.getAttendanceID());
                txtemployeeid.setText(selected.getEmployeeID());
                txdate.setText(selected.getDate().toString());
                txtpay.setText(String.valueOf(selected.getOvertime_pay()));
                txtintime.setText(selected.getCheckInTime().toString());
                txtouttime.setText(selected.getCheckOutTime().toString());
                cmbStatus.setValue(selected.getStatus());

                btnupdate.setDisable(false);
                btndalete.setDisable(false);
                btnsave.setDisable(true);
            }
        });
    }

    @FXML
    void GoTosaveOnAction(ActionEvent event) {
        try {
            String attendanceID = lblatid.getText();
            String employeeID = txtemployeeid.getText();
            Date date = Date.valueOf(txdate.getText());
            double overtimePay = Double.parseDouble(txtpay.getText());
            Time checkInTime = Time.valueOf(txtintime.getText());
            Time checkOutTime = Time.valueOf(txtouttime.getText());
            String status = cmbStatus.getValue();

            Attendancedto attendancedto = new Attendancedto(attendanceID, employeeID, date, overtimePay, checkInTime, checkOutTime, status);

            boolean isSaved = attendanceBO.save(attendancedto);
            if (isSaved) {
                loadTableData();
                clearForm();
                new Alert(Alert.AlertType.INFORMATION, "Attendance record saved successfully!").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Attendance record save failed!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Invalid input or save failed!").show();
        }

    }

    @FXML
    void GoToupdateOnAction(ActionEvent event) {
        try {
            String attendanceID = lblatid.getText();
            String employeeID = txtemployeeid.getText();
            Date date = Date.valueOf(txdate.getText());
            double overtimePay = Double.parseDouble(txtpay.getText());
            Time checkInTime = Time.valueOf(txtintime.getText());
            Time checkOutTime = Time.valueOf(txtouttime.getText());
            String status = cmbStatus.getValue();

            Attendancedto attendancedto = new Attendancedto(attendanceID, employeeID, date, overtimePay, checkInTime, checkOutTime, status);

            boolean isUpdated = attendanceBO.update(attendancedto);
            if (isUpdated) {
                loadTableData();
                clearForm();
                new Alert(Alert.AlertType.INFORMATION, "Attendance record updated successfully!").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Attendance record update failed!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Invalid input or update failed!").show();
        }
    }

    @FXML
    void GoTodeleteOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this attendance record?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> response = alert.showAndWait();

        if (response.isPresent() && response.get() == ButtonType.YES) {
            try {
                String attendanceId = lblatid.getText();
                boolean isDeleted = attendanceBO.delete(attendanceId);
                if (isDeleted) {
                    loadTableData();
                    clearForm();
                    new Alert(Alert.AlertType.INFORMATION, "Attendance record deleted successfully.").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Attendance record delete failed.").show();
                }
            } catch (SQLException e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Failed to delete attendance record.").show();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    void GoToresertOnAction(ActionEvent event) {
        clearForm();
        try {
            loadNextId();
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load next ID.").show();
        }
        btnsave.setDisable(false);
        btnupdate.setDisable(true);
        btndalete.setDisable(true);
        tbtable.getSelectionModel().clearSelection();
    }

    private void loadTableData() throws SQLException, ClassNotFoundException {
        ArrayList<Attendancedto> attendanceDtoList = (ArrayList<Attendancedto>) (ArrayList<Attendancedto>) attendanceBO.getAllAttendance();
        ObservableList<AttendanceTm> list = FXCollections.observableArrayList();

        for (Attendancedto dto : attendanceDtoList) {
            AttendanceTm tm = new AttendanceTm(
                    dto.getAttendanceID(),
                    dto.getEmployeeID(),
                    dto.getDate(),
                    dto.getOvertime_pay(),
                    dto.getCheckInTime(),
                    dto.getCheckOutTime(),
                    dto.getStatus()
            );
            list.add(tm);
        }
        tbtable.setItems(list);
    }

    private void loadNextId() throws SQLException {
        String nextId = attendanceBO.getNextId();
        lblatid.setText(nextId);
    }

    private void clearForm() {
        lblatid.setText("");
        txtemployeeid.clear();
        txdate.clear();
        txtpay.clear();
        txtintime.clear();
        txtouttime.clear();
        cmbStatus.setValue(null);
        btnsave.setDisable(false);
        btnupdate.setDisable(true);
        btndalete.setDisable(true);
    }

    public void GoToreportOnAction(ActionEvent actionEvent) {
    }
}
