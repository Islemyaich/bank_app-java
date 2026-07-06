package bank.bank_javafx_sql;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class DatabaseTest {
    private static final String URL = "jdbc:mysql://localhost:3306/database"; // Modifier selon votre base
    private static final String USER = "root"; // Nom d'utilisateur
    private static final String PASSWORD = "root357415";

    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args) {
        // Database connection details
        // Replace with your password


            String query = "INSERT INTO clients (cin, nom, prenom, telephone) VALUES (?, ?, ?, ?)";

            try (Connection con = connect();
                 PreparedStatement stmt = con.prepareStatement(query)) {

                // Set the parameter values
                stmt.setInt(1, 11100011); // cin
                stmt.setString(2, "yaich");      // nom
                stmt.setString(3, "farah");       // prenom
                stmt.setInt(4, 11223344); // telephone

                // Execute the query
                int rowsInserted = stmt.executeUpdate();
                System.out.println(rowsInserted + " row(s) inserted.");

            } catch (SQLException e) {
                e.printStackTrace();
            }

    }
}
