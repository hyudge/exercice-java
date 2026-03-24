package exercice;

public class quatretrois {

	    public static void main(String[] args) {

	        int[] notes = {12, 8, 15, 3, 19, 7, 14, 5};

	        for (int note : notes) {

	            // ignorer les notes < 5
	            if (note < 5) {
	                continue;
	            }

	            // arrêter si on trouve 19
	            if (note == 19) {
	                break;
	            }

	            // afficher les notes >= 10
	            if (note >= 10) {
	                System.out.println(note);
	            }
	        }
	    }
	
}
