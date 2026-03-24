package exercice;

public class Main {

    public static void main(String[] args) {

        Livre livre1 = new Livre();

        livre1.setTitre("Le Petit Prince");
        livre1.setAuteur("Antoine de Saint-Exupéry");
        livre1.setNombrePages(96);

        System.out.println("Titre du livre : " + livre1.getTitre());
    }
}