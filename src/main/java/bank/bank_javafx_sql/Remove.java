package bank.bank_javafx_sql;

import java.sql.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class Remove {

    @FXML
    private Button remove_button;
    @FXML
    private Button cancel;
    @FXML
    private TextField remove_text;
    @FXML
    private Label verif_pass; // Label to display verification messages

    @FXML
    protected void cancelButtonOnAction(ActionEvent event) {
        Stage stage1 = (Stage) cancel.getScene().getWindow();
        stage1.close();
    }

    @FXML
    public void DeleteButtonOnAction(ActionEvent event) {
        Delete();
    }

    @FXML
    protected void deleteClientOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Confirmation");
        alert.setHeaderText("Are you sure you want to delete this client?");
        alert.setContentText("ID: " + remove_text.getText());

        if (alert.showAndWait().get() == ButtonType.OK) {
            // Proceed with deletion logic
            Delete();
        }
    }

    public void Delete() {
        String ID = remove_text.getText();

        if (ID.isEmpty()) {
            verif_pass.setText("Please enter a valid client ID.");
            return;
        }

        try {
            int id = Integer.parseInt(ID); // Convert ID to integer
            DatabaseTest connectionNow = new DatabaseTest();
            Connection connectDB = connectionNow.connect();

            // Retrieve the cin_client of the given id
            String getCin = "SELECT cin_client FROM comptes WHERE id_compte = ?";
            try (PreparedStatement cinStmt = connectDB.prepareStatement(getCin)) {
                cinStmt.setInt(1, id);
                try (ResultSet cinResult = cinStmt.executeQuery()) {

                    // Declare cin variable to store the cin_client value
                    String cin = null;

                    // Check if the client exists and retrieve the cin
                    if (cinResult.next()) {
                        cin = cinResult.getString("cin_client"); // Get the cin_client value
                    }

                    // Ensure cin is not null before proceeding with the delete queries
                    if (cin != null) {
                        // Delete from comptes table using the id
                        String deleteCompte = "DELETE FROM comptes WHERE id_compte = ?";
                        try (PreparedStatement compteStmt = connectDB.prepareStatement(deleteCompte)) {
                            compteStmt.setInt(1, id);
                            int comptesDeleted = compteStmt.executeUpdate();

                            // Delete from clients table using the cin
                            String deleteClient = "DELETE FROM clients WHERE cin = ?";
                            try (PreparedStatement clientStmt = connectDB.prepareStatement(deleteClient)) {
                                clientStmt.setString(1, cin); // Use cin here
                                int rowsDeleted = clientStmt.executeUpdate();
                                // Check if deletion was successful and provide feedback
                                if (rowsDeleted > 0 && comptesDeleted > 0) {
                                    verif_pass.setText("Client deleted successfully.");
                                } else {
                                    verif_pass.setText("Error deleting the client or account.");
                                }
                            }
                        }
                    } else {
                        // Handle case where no matching client was found in the comptes table
                        verif_pass.setText("No client found with the given ID.");
                    }
                }
            }

        } catch (SQLException e) {
            // Handle SQLException
            verif_pass.setText("Database error occurred.");
            e.printStackTrace();
        } catch (NumberFormatException e) {
            // Handle invalid ID format
            verif_pass.setText("Please enter a valid numeric ID.");
            e.printStackTrace();
        }
    }
}
