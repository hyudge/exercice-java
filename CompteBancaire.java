package exercice;

public class CompteBancaire {

    private String titulaire;
    private double solde;

    // Constructeur
    public CompteBancaire(String titulaire, double solde) {
        this.setTitulaire(titulaire);
        this.setSolde(solde);
    }

    // Getter titulaire
    public String getTitulaire() {
        return this.titulaire;
    }

    // Setter titulaire
    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }

    // Getter solde
    public double getSolde() {
        return this.solde;
    }

    // Setter solde avec validation
    public void setSolde(double solde) {
        if (solde >= 0) {
            this.solde = solde;
        } else {
            System.out.println("Le solde ne peut pas être négatif.");
        }
    }
}