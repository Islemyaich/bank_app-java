package bank.bank_javafx_sql;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;

public class OperationsController {

    @FXML
    private ComboBox<String> comboOperationType;
    @FXML
    private ComboBox<Integer> comboCompteSource;  // ComboBox for source account
    @FXML
    private ComboBox<Integer> comboCompteDestination;  // ComboBox for destination account
    @FXML
    private TextField txtMontant;

    // Initialize ComboBoxes with data from the database
    @FXML
    public void initialize() {
        // Populate operation type ComboBox
        comboOperationType.setItems(FXCollections.observableArrayList("retrait", "versement", "virement"));

        // Populate compte source and destination ComboBoxes
        try (Connection con = DatabaseTest.connect();
             PreparedStatement stmt = con.prepareStatement("SELECT id_compte FROM comptes");
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int idCompte = rs.getInt("id_compte");
                comboCompteSource.getItems().add(idCompte);
                comboCompteDestination.getItems().add(idCompte);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Handle the button click event to insert an operation and update balances
    @FXML
    public void handleInsertOperation(ActionEvent event) {
        String typeOperation = comboOperationType.getValue();
        double montant = Double.parseDouble(txtMontant.getText());
        Integer compteSource = comboCompteSource.getValue();  // Get selected Compte Source ID
        Integer compteDestination = comboCompteDestination.getValue();  // Get selected Compte Destination ID
        Date dateOperation = new Date();  // Get the current date and time

        // Start a transaction to ensure both tables are updated correctly
        try (Connection con = DatabaseTest.connect()) {
            con.setAutoCommit(false);  // Begin transaction

            // Step 1: Insert the operation into the operations table
            String insertQuery = "INSERT INTO operations (type_operation, montant, compte_source, compte_destination, date_operation) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement stmt = con.prepareStatement(insertQuery)) {
                stmt.setString(1, typeOperation);
                stmt.setDouble(2, montant);
                stmt.setObject(3, compteSource);  // Use compteSource (nullable for versement)
                stmt.setObject(4, compteDestination);  // Use compteDestination (nullable for retrait)
                stmt.setTimestamp(5, new Timestamp(dateOperation.getTime()));  // Convert to SQL timestamp

                stmt.executeUpdate();
            }

            // Step 2: Handle balance updates based on operation type
            if ("retrait".equals(typeOperation)) {
                if (compteSource != null) {
                    // Deduct amount from source account
                    if (isSufficientBalance(con, compteSource, montant)) {
                        updateBalance(con, compteSource, -montant);
                    } else {
                        throw new SQLException("Insufficient balance in source account.");
                    }
                }
            } else if ("virement".equals(typeOperation)) {
                if (compteSource != null && compteDestination != null) {
                    // Deduct from source and add to destination
                    if (isSufficientBalance(con, compteSource, montant)) {
                        updateBalance(con, compteSource, -montant);
                        updateBalance(con, compteDestination, montant);
                    } else {
                        throw new SQLException("Insufficient balance in source account for transfer.");
                    }
                }
            }

            // Commit transaction if both operations are successful
            con.commit();
            System.out.println("Operation and balances updated successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
            // Rollback transaction if there is an error
            try (Connection con = DatabaseTest.connect()) {
                con.rollback();
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
        }
    }

    // Helper method to update account balance
    private void updateBalance(Connection con, int accountId, double amount) throws SQLException {
        String updateBalanceQuery = "UPDATE comptes SET solde = solde + ? WHERE id_compte = ?";
        try (PreparedStatement stmt = con.prepareStatement(updateBalanceQuery)) {
            stmt.setDouble(1, amount);
            stmt.setInt(2, accountId);
            stmt.executeUpdate();
        }
    }

    // Helper method to check if sufficient balance is available
    private boolean isSufficientBalance(Connection con, int accountId, double amount) throws SQLException {
        String checkBalanceQuery = "SELECT solde FROM comptes WHERE id_compte = ?";
        try (PreparedStatement stmt = con.prepareStatement(checkBalanceQuery)) {
            stmt.setInt(1, accountId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    double currentBalance = rs.getDouble("solde");
                    return currentBalance >= amount;
                }
            }
        }
        return false;
    }
}
