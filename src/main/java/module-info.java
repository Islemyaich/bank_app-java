module bank.bank_javafx_sql {


    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires org.controlsfx.controls;

    requires java.sql;
    requires mysql.connector.j;
    requires java.desktop;

    opens bank.bank_javafx_sql;
}