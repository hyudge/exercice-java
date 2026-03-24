package exercice;

public class Maincompte {

    public static void main(String[] args) {

        CompteBancaire compte = new CompteBancaire("Hugo", 500);

        System.out.println("Titulaire : " + compte.getTitulaire());
        System.out.println("Solde : " + compte.getSolde());

        // Test setter
        compte.setSolde(800);
        System.out.println("Nouveau solde : " + compte.getSolde());

        // Test solde négatif
        compte.setSolde(-100);
    }
}
