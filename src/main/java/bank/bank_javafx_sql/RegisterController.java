package bank.bank_javafx_sql;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.stage.StageStyle;


import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.sql.Connection ;
import java.sql.Statement;

public class RegisterController implements Initializable {

        @FXML
        private Button cancel_login;
        @FXML
        private ImageView ImageBView;
        @FXML
        private Label sing_up1;
        @FXML
        private  PasswordField password;
        @FXML
        private  PasswordField confirm_password;
        @FXML
        private Label verif_pass;
        @FXML
        private Label verif_singUP;
        @FXML
        private  TextField cin;
        @FXML
        private  TextField nom;
        @FXML
        private  TextField prenom;
        @FXML
        private  TextField numero_de_telephone;
        @FXML
        private TextField solde;
        @FXML
        private ChoiceBox<String> compte;

        private String[] comptes = {"courant","epargne"};
        private String mycompte;

    @Override
    public void initialize(URL url, ResourceBundle res) {
        File ImageBFile = new File("src/main/java/bank/bank_javafx_sql/Capture d'écran 2024-11-30 122825.png");
        Image ImageBImage = new Image(ImageBFile.toURI().toString());
        ImageBView.setImage(ImageBImage);

        compte.getItems().addAll(comptes);
        compte.setOnAction(this::getCompte);
    }

    @FXML
    protected void cancelButtonOnAction(ActionEvent event) {
        Stage stage1 = (Stage) cancel_login.getScene().getWindow();
        stage1.close();

    }
    @FXML
    public void registerButtonOnAction(ActionEvent event) {
        if(password.getText().equals(confirm_password.getText())){
            registerUser();
            verif_pass.setText("");
        }
        else {
            verif_pass.setText("pass not match '( ");
        }
    }

    public void getCompte(ActionEvent event) {
        mycompte = compte.getValue();
    }

    public void registerUser(){
        DatabaseTest connectionNow = new DatabaseTest();
        Connection connectDB = connectionNow.connect();

        int CIN = Integer.parseInt(cin.getText());
        String NOM=nom.getText();
        String PRENOM=prenom.getText();
        int N_TELE= Integer.parseInt(numero_de_telephone.getText());
        String PASS = password.getText();
        String soldeText = solde.getText();

        verif_singUP.setText("");

        // Validate account type and solde
        if (mycompte == null || mycompte.trim().isEmpty()) {
            verif_singUP.setText("Plz, Select an account type."); // Update the label
            return;
        }

        if (mycompte.equals("epargne") && (soldeText == null || soldeText.isEmpty())) {
            verif_singUP.setText("'epargne' accounts: must be not empty.");
            return;
        }

        BigDecimal SOLDE = null; // Solde can be null for 'courant' accounts
        if (!soldeText.isEmpty()) {
            SOLDE = new BigDecimal(soldeText);
        }

        String insertClient = "INSERT INTO clients (cin, nom, prenom, telephone) VALUES (?, ?, ?, ?)";
        String insertCompte = "INSERT INTO comptes (cin_client, pin, solde, date_ouverture, type_compte, decouvert, taux_interet) "
                            + "VALUES (?, ?, ?, CURDATE(), ?, 0, 0)";

        try {
            // Insert into clients
            PreparedStatement clientStmt = connectDB.prepareStatement(insertClient);
            clientStmt.setInt(1, CIN);
            clientStmt.setString(2, NOM);
            clientStmt.setString(3, PRENOM);
            clientStmt.setInt(4, N_TELE);
            clientStmt.executeUpdate();

            // Insert into comptes
            PreparedStatement compteStmt = connectDB.prepareStatement(insertCompte);
            compteStmt.setInt(1, CIN); // Foreign key
            compteStmt.setString(2, PASS);// PIN
            if (SOLDE != null) {
                compteStmt.setBigDecimal(3, SOLDE);// Set solde if it's not null
            } else {
                compteStmt.setBigDecimal(3, BigDecimal.ZERO);// Set solde as 0 for 'courant'
            }
            compteStmt.setString(4, mycompte);
            compteStmt.executeUpdate();

            sing_up1.setText("welcome user <3");
        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
            sing_up1.setText("Registration failed. Plz try again '(");
        }
    }

}
