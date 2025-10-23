module lk.ijse.teafactory {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    requires static lombok;
    requires mysql.connector.j;


    opens lk.ijse.teafactory.Controller to javafx.fxml;
    opens lk.ijse.teafactory.dto.Tm to javafx.base;
    exports lk.ijse.teafactory;
}