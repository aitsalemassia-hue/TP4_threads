package exercice5;

public class TestGare {

	public static void main(String[] args) {
		Gare gare = new Gare();
		// 1) Créer plusieurs passagers
		for (int i = 1; i <= 5; i++) {
			Thread t = new Thread(new Passager("Passager-" + i, gare));
			t.start();
		}
		
		
		// 2) Créer un train avec une capacité limitée
		Train train = new Train(gare, 3, 3000, 2000);
		train.start();
		

	}

}
