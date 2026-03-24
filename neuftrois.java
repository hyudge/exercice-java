package exercice;

public class neuftrois {
	import java.util.ArrayList;
	import java.util.List;

	// 1. Interface
	interface ReglePrix {

	    double appliquer(double prix);

	    default double limiter(double valeur, double min, double max) {
	        if (valeur < min) return min;
	        if (valeur > max) return max;
	        return valeur;
	    }
	}

	// 2. Remise fixe
	class RemiseFixe implements ReglePrix {

	    private double montantRemise;

	    public RemiseFixe(double montantRemiseFixe) {
	        this.montantRemise = montantRemiseFixe;
	    }

	    @Override
	    public double appliquer(double prix) {
	        return prix - montantRemise;
	    }
	}

	// 3. Remise pourcentage
	class RemisePourcentage implements ReglePrix {

	    private double pourcentageRemise;
	    private double plafondRemise;

	    public RemisePourcentage(double pourcentageRemise, double plafondRemise) {
	        this.pourcentageRemise = pourcentageRemise;
	        this.plafondRemise = plafondRemise;
	    }

	    @Override
	    public double appliquer(double prix) {
	        double remise = prix * (pourcentageRemise / 100);
	        remise = limiter(remise, 0, plafondRemise);
	        return prix - remise;
	    }
	}

	// 4. TVA
	class TVA implements ReglePrix {

	    private double tauxTVA;

	    public TVA(double tauxTVA) {
	        this.tauxTVA = tauxTVA;
	    }

	    @Override
	    public double appliquer(double prix) {
	        return prix + (prix * tauxTVA / 100);
	    }
	}

	// 5. Pipeline abstrait
	abstract class PipelinePrix {

	    public double appliquerToutes(List<ReglePrix> regles, double prixInitial) {
	        double prixFinal = prixInitial;

	        for (ReglePrix regle : regles) {
	            prixFinal = regle.appliquer(prixFinal);
	        }

	        return prixFinal;
	    }
	}

	// 6. Main
	public class Main extends PipelinePrix {

	    public static void main(String[] args) {

	        Main pipeline = new Main();

	        List<ReglePrix> regles = new ArrayList<>();

	        regles.add(new RemiseFixe(10));            // -10€
	        regles.add(new RemisePourcentage(20, 15)); // -20% max 15€
	        regles.add(new TVA(20));                   // +20%

	        double prixInitial = 100;

	        double prixFinal = pipeline.appliquerToutes(regles, prixInitial);

	        System.out.println("Prix final : " + prixFinal);
	    }
	}
}
