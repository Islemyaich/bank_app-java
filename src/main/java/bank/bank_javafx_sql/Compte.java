package bank.bank_javafx_sql;

import java.util.Date;

public class Compte {
    private int idCompte;
    private double solde;
    private Date dateOuverture;
    private String typeCompte;
    private double decouvert;
    private double tauxInteret;
    private String pin;

    // Constructor
    public Compte(int idCompte, double solde, Date dateOuverture, String typeCompte, double decouvert, double tauxInteret, String pin) {
        this.idCompte = idCompte;
        this.solde = solde;
        this.dateOuverture = dateOuverture;
        this.typeCompte = typeCompte;
        this.decouvert = decouvert;
        this.tauxInteret = tauxInteret;
        this.pin = pin;
    }

    // Getters and Setters
    public int getIdCompte() { return idCompte; }
    public void setIdCompte(int idCompte) { this.idCompte = idCompte; }

    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }

    public Date getDateOuverture() { return dateOuverture; }
    public void setDateOuverture(Date dateOuverture) { this.dateOuverture = dateOuverture; }

    public String getTypeCompte() { return typeCompte; }
    public void setTypeCompte(String typeCompte) { this.typeCompte = typeCompte; }

    public double getDecouvert() { return decouvert; }
    public void setDecouvert(double decouvert) { this.decouvert = decouvert; }

    public double getTauxInteret() { return tauxInteret; }
    public void setTauxInteret(double tauxInteret) { this.tauxInteret = tauxInteret; }

    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }
}
