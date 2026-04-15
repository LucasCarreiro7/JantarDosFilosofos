import java.util.concurrent.Semaphore;

public class Filosofo extends Thread {

    private String nome;
    private Semaphore esquerda;
    private Semaphore direita;
    private int vezesComeu = 0;

    public Filosofo(String nome, Semaphore esquerda, Semaphore direita) {
        this.nome = nome.toUpperCase();
        this.esquerda = esquerda;
        this.direita = direita;
        System.out.println("O FILÓSOFO " + this.nome + " SE SENTOU À MESA");
    }

    private void pensar() throws InterruptedException {
        System.out.println(nome + " ESTÁ PENSANDO");
        Thread.sleep((int) (Math.random() * 2000));
    }

    private void comer() throws InterruptedException {
        System.out.println(nome + " ESTÁ COMENDO");
        Thread.sleep((int) (Math.random() * 2000));
        vezesComeu++;
    }

    public void run() {
        try {
            while (true) {
                pensar();

                esquerda.acquire();
                System.out.println(nome + " PEGOU O GARFO ESQUERDO");

                direita.acquire();
                System.out.println(nome + " PEGOU O GARFO DIREITO");

                comer();
                esquerda.release();
                direita.release();

                System.out.println(nome + " SOLTOU OS GARFOS");
                System.out.println("VEZES QUE " + nome + " COMEU: " + vezesComeu + "\n");

                if (breakRun()) {
                    break;
                }

            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public Boolean breakRun() {
        if (vezesComeu >= 5) {
            System.out.println("== O FILÓSOFO " + nome + " ESTÁ SATISFEITO! ==");
            return true;
        } else {
            return false;
        }
    }
}