package bank.bank_javafx_sql;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

public class MainUser extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main_ADMIN.class.getResource("/user.fxml"));
        Parent root = fxmlLoader.load(); // Only load it once
        stage.initStyle(StageStyle.UNDECORATED);
        Scene scene = new Scene(root, 520, 400); // Use the loaded root
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        System.out.println(Main_ADMIN.class.getResource("/user.fxml"));

        launch();

    }
}
