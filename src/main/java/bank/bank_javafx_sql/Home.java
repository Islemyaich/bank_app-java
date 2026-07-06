package bank.bank_javafx_sql;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.net.URL;
import java.sql.*;
import java.util.Date;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Home implements Initializable {

    @FXML
    private Button add;
    @FXML
    private Button remove;
    @FXML
    private Button comptes;
    @FXML
    private Button cancel;
    @FXML
    private ImageView ImageView;
    @FXML
    private TableView<Client> accountTable1;
    @FXML
    private TableView<Compte> accountTable2;
    @FXML
    private TableColumn<Compte, Integer> idColumn;
    @FXML
    private TableColumn<Compte, Integer> cinColumn;
    @FXML
    private TableColumn<Compte, String> nomColumn;
    @FXML
    private TableColumn<Compte, String> prenomColumn;
    @FXML
    private TableColumn<Compte, Integer> telephoneColumn;
    @FXML
    private TableColumn<Compte, Double> soldeColumn;
    @FXML
    private TableColumn<Compte, String> dateColumn;
    @FXML
    private TableColumn<Compte, String> typeColumn;
    @FXML
    private TableColumn<Compte, Double> decouvertColumn;
    @FXML
    private TableColumn<Compte, Double> taux_interetColumn;
    @FXML
    private TableColumn<Compte, String> pinColumn;

    ObservableList<Compte> search = FXCollections.observableArrayList();
    ObservableList<Client> search2 = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        File ImageFile = new File("src/main/java/bank/bank_javafx_sql/img.png");
        Image ImageImage = new Image(ImageFile.toURI().toString());
        ImageView.setImage(ImageImage);

    }

    @FXML
    public void AfficheButtonOnAction(ActionEvent event) {
        DatabaseTest connectionNow = new DatabaseTest();
        Connection connectDB = connectionNow.connect();

        String sqlCompte = "select id_compte,solde,date_ouverture,type_compte,decouvert,taux_interet,pin from comptes;";
        String sqlClient = "SELECT * FROM clients;";

        try {

            Statement statement1 = connectDB.createStatement();
            ResultSet queryOutput1 = statement1.executeQuery(sqlCompte);
            Statement statement2 = connectDB.createStatement();
            ResultSet queryOutput2 = statement2.executeQuery(sqlClient);
            while (queryOutput1.next() && queryOutput2.next()) {
                Integer queryId = queryOutput1.getInt("id_compte");
                Double querySolde = queryOutput1.getDouble("solde");
                Date queryDateOuverture = queryOutput1.getDate("date_ouverture");
                String queryTypeCompte = queryOutput1.getString("type_compte");
                Double queryDecouvert = queryOutput1.getDouble("decouvert");
                Double queryTauxInteret = queryOutput1.getDouble("taux_interet");
                String queryPin = queryOutput1.getString("pin");

                Integer queryCin = queryOutput2.getInt("cin");
                String queryNom = queryOutput2.getString("nom");
                String queryPrenom = queryOutput2.getString("prenom");
                Integer queryTelephone = queryOutput2.getInt("telephone");

                search.add(new Compte(queryId, querySolde, queryDateOuverture, queryTypeCompte, queryDecouvert, queryTauxInteret, queryPin));
                search2.add(new Client(queryCin, queryNom, queryPrenom, queryTelephone));
            }

            cinColumn.setCellValueFactory(new PropertyValueFactory<>("cin"));
            idColumn.setCellValueFactory(new PropertyValueFactory<>("idCompte"));
            nomColumn.setCellValueFactory(new PropertyValueFactory<>("nom"));
            prenomColumn.setCellValueFactory(new PropertyValueFactory<>("prenom"));
            telephoneColumn.setCellValueFactory(new PropertyValueFactory<>("telephone"));
            soldeColumn.setCellValueFactory(new PropertyValueFactory<>("solde"));
            dateColumn.setCellValueFactory(new PropertyValueFactory<>("dateOuverture"));
            typeColumn.setCellValueFactory(new PropertyValueFactory<>("typeCompte"));
            decouvertColumn.setCellValueFactory(new PropertyValueFactory<>("decouvert"));
            taux_interetColumn.setCellValueFactory(new PropertyValueFactory<>("tauxInteret"));
            pinColumn.setCellValueFactory(new PropertyValueFactory<>("pin"));

            accountTable1.setItems(search2);
            accountTable2.setItems(search);


        }catch (SQLException e){
            Logger.getLogger(Home.class.getName()).log(Level.SEVERE, null, e);
            e.printStackTrace();
        }
    }

    @FXML
    protected void cancelButtonOnAction(ActionEvent event) {
        Stage stage1 = (Stage) cancel.getScene().getWindow();
        stage1.close();
        Platform.exit();
    }
    @FXML
    public void AddButtonOnAction(ActionEvent event) {
        createAccountForm();
    }

    @FXML
    public void RemoveButtonOnAction(ActionEvent event) {
        removeAccountForm();
    }

    public void removeAccountForm() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Main_ADMIN.class.getResource("/remove.fxml"));
            Parent root = fxmlLoader.load(); // Only load it once
            Stage stage = new Stage();
            stage.initStyle(StageStyle.UNDECORATED);
            Scene scene = new Scene(root, 203, 182); // Use the loaded root
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void createAccountForm() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Main_ADMIN.class.getResource("/register.fxml"));
            Parent root = fxmlLoader.load(); // Only load it once
            Stage stage = new Stage();
            stage.initStyle(StageStyle.UNDECORATED);
            Scene scene = new Scene(root, 578, 545); // Use the loaded root
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
