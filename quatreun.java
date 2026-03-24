package exercice;


import java.util.Scanner;

public class quatreun {
	
	 public static void main(String[] args) {

	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Entrez un nombre entier : ");
	        int nombre = scanner.nextInt();

	        // Analyse positif / négatif / nul
	        if (nombre > 0) {
	            System.out.println("Le nombre est positif.");

	            if (nombre % 2 == 0) {
	                System.out.println("Le nombre est pair.");
	                System.out.println("Le nombre est à la fois positif et pair.");
	            } else {
	                System.out.println("Le nombre est impair.");
	            }

	        } else if (nombre < 0) {
	            System.out.println("Le nombre est négatif.");

	            if (nombre % 2 == 0) {
	                System.out.println("Le nombre est pair.");
	            } else {
	                System.out.println("Le nombre est impair.");
	            }

	        } else {
	            System.out.println("Le nombre est nul.");
	            System.out.println("Le nombre est pair.");
	        }

	        scanner.close();
	    }
	}

