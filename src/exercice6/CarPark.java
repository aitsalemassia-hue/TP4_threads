package exercice6;

import java.util.Random;

public class CarPark {
	private int capacity;

    public CarPark(int capacity) {
        this.capacity = capacity; // nombre de places libres au départ
    }

    public synchronized void arrive() {
        System.out.println(Thread.currentThread().getName() + " arrive");
        
        while (capacity == 0) {
            System.out.println(Thread.currentThread().getName() + " attend...");

            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        
        capacity--;

        System.out.println(Thread.currentThread().getName()
                + " entre dans le parking [il reste " + capacity + " place(s)]");
    }

    public synchronized void depart() {
        System.out.println(Thread.currentThread().getName() + " repart");
        capacity++;
        notifyAll();
    }

    public static void main(String args[]) {
        CarPark carpark = new CarPark(4); // parking de 4 places
        Random r = new Random();

        for (int i = 0; i < 100; i++) {
            try {
                Thread.sleep(r.nextInt(5) * 1000); // 0 à 5 secondes entre deux voitures
            } catch (InterruptedException e) {
            }
            new Thread(new Cars("voiture" + i, carpark)).start();
        }
    }

}
