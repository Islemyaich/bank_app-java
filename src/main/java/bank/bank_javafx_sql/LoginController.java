package bank.bank_javafx_sql;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.stage.StageStyle;

import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ResourceBundle;

public class LoginController implements Initializable {
    @FXML
    private Button cancelButton;
    @FXML
    private Button registerButton;
    @FXML
    private Label loginMessageLabel;
    @FXML
    private ImageView imageBImageView;
    @FXML
    private ImageView lockImageView;
    @FXML
    private TextField usernameTextField;
    @FXML
    private PasswordField enterPasswordField;

    @Override
    public void initialize(URL url, ResourceBundle res)
    {
        File imageBFile = new File("src/main/java/bank/bank_javafx_sql/Capture d'écran 2024-12-01 121108.png");
        Image imageBImage = new Image(imageBFile.toURI().toString());
        imageBImageView.setImage(imageBImage);
        File lockImageFile = new File("src/main/java/bank/bank_javafx_sql/Capture d'écran 2024-12-01 215322.png");
        Image lockImageImage = new Image(lockImageFile.toURI().toString());
        lockImageView.setImage(lockImageImage);
    }


   public void loginButtonOnAction(ActionEvent event)
    {

        if (usernameTextField.getText().isBlank()==false && enterPasswordField.getText().isBlank()==false)
        {
            validateLogin();
        }
        else
        {
            loginMessageLabel.setText("Please enter your coordinates '( ");
        }
    }

    @FXML
    protected void cancelButtonOnAction(ActionEvent event) {
        Stage stage1 = (Stage) cancelButton.getScene().getWindow();
        stage1.close();
    }

    public void validateLogin(){
        DatabaseTest connectionNow = new DatabaseTest();
        Connection connectDB = connectionNow.connect();

        String verifyLogin = "SELECT count(1) FROM admin WHERE username = '" + usernameTextField.getText() +"' AND password ='" + enterPasswordField.getText() + "'" ;

        try{

            Statement statement = connectDB.createStatement();
            ResultSet queryResult = statement.executeQuery(verifyLogin);

            while(queryResult.next()){
            if(queryResult.getInt(1)==1) {
                //loginMessageLabel.setText("correct login :) ");
                goHomeForm();
            }
            else{
                loginMessageLabel.setText("wrong login x( please try again ");}
            }

        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

    public void goHomeForm() {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(Main_ADMIN.class.getResource("/home.fxml"));
            Parent root = fxmlLoader.load(); // Only load it once
            Stage stage = new Stage();
            stage.initStyle(StageStyle.UNDECORATED);
            Scene scene = new Scene(root, 543, 420); // Use the loaded root
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            e.getCause();
        }
    }

}