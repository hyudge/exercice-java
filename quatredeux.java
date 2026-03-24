package exercice;

import java.util.Scanner;

public class quatredeux {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int nombre;
        String recommencer;

        do {

            System.out.print("Entrez un nombre entre 1 et 10 : ");
            nombre = scanner.nextInt();

            if (nombre >= 1 && nombre <= 10) {

                for (int i = 1; i <= 10; i++) {
                    System.out.println(nombre + " x " + i + " = " + (nombre * i));
                }

            } else {
                System.out.println("Nombre invalide. Veuillez entrer un nombre entre 1 et 10.");
            }

            System.out.print("Voulez-vous recommencer ? (oui/non) : ");
            recommencer = scanner.next();

        } while (recommencer.equalsIgnoreCase("oui"));

        scanner.close();
    }
}