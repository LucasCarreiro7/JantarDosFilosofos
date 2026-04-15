import java.util.concurrent.Semaphore;

public class Mesa {

    public void run() {
        Semaphore[] garfos = new Semaphore[5];
        for(int i = 0; i < 5; i++) {
            garfos[i] = new Semaphore(1);
        }
    
        Filosofo f1 = new Filosofo("René Descartes", garfos[0], garfos[(1) % 5]);
        Filosofo f2 = new Filosofo("Immanuel Kant", garfos[1], garfos[(2) % 5]);
        Filosofo f3 = new Filosofo("Sócrates", garfos[2], garfos[(3) % 5]);
        Filosofo f4 = new Filosofo("Aristóteles", garfos[3], garfos[(4) % 5]);
        Filosofo f5 = new Filosofo("Georg Hegel", garfos[4], garfos[(0) % 5]);

        f1.start();
        f2.start();
        f3.start();
        f4.start();
        f5.start();
    }

}