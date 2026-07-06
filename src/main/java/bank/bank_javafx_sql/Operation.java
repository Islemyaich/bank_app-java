package bank.bank_javafx_sql;

import java.util.Date;

public class Operation {
    private int idOperation;
    private String typeOperation;
    private double montant;
    private int compteSource;
    private int compteDestination;
    private Date dateOperation;

    // Constructor
    public Operation(int idOperation, String typeOperation, double montant, int compteSource, int compteDestination, Date dateOperation) {
        this.idOperation = idOperation;
        this.typeOperation = typeOperation;
        this.montant = montant;
        this.compteSource = compteSource;
        this.compteDestination = compteDestination;
        this.dateOperation = dateOperation;
    }

    // Getters and Setters
    public int getIdOperation() { return idOperation; }
    public void setIdOperation(int idOperation) { this.idOperation = idOperation; }

    public String getTypeOperation() { return typeOperation; }
    public void setTypeOperation(String typeOperation) { this.typeOperation = typeOperation; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public int getCompteSource() { return compteSource; }
    public void setCompteSource(int compteSource) { this.compteSource = compteSource; }

    public int getCompteDestination() { return compteDestination; }
    public void setCompteDestination(int compteDestination) { this.compteDestination = compteDestination; }

    public Date getDateOperation() { return dateOperation; }
    public void setDateOperation(Date dateOperation) { this.dateOperation = dateOperation; }
}
