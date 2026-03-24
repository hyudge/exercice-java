package exercice;

	import java.util.ArrayList;
	import java.util.List;

	public class dixtrois {
	    public static void main(String[] args) {

	        // Création de la liste
	        List<String> noms = new ArrayList<>();

	        // Ajouter des éléments
	        noms.add("Alice");
	        noms.add("Bob");
	        noms.add("Charlie");

	        // Afficher toute la liste
	        System.out.println("Liste : " + noms);

	        // Accéder à un élément (index 0 = premier)
	        System.out.println("Premier nom : " + noms.get(0));

	        // Supprimer un élément
	        noms.remove("Bob");

	        // Afficher après suppression
	        System.out.println("Après suppression : " + noms);
	    }
	}

