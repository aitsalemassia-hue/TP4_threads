package exercice5;

public class Train extends Thread {
	private final Gare gare;
	private final long delaiArrivee;
	private final long delaiStation;
	private final int places;

	public Train(Gare gare, int places, long arriveeMs, long stationMs) {
		this.gare = gare;
		this.delaiArrivee = arriveeMs;
		this.delaiStation = stationMs;
		this.places = places;
	}

	@Override
	public void run() {
		try {
			// 1) Simuler le délai avant l’arrivée
			Thread.sleep(delaiArrivee);

			// 2) Signaler l’arrivée du train à la gare

			gare.arriveeTrain(places);

			// 3) Simuler le temps de stationnement

			Thread.sleep(delaiStation);

			// 4) Signaler le départ du train

			gare.departTrain();

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

}
