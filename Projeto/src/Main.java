import java.util.Random;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("Vamos iniciar a batalha!");

        Guerreiro guerreiro = new Guerreiro("Pineti", 100, 25);
        Mago mago = new Mago("Juan", 80, 30);

        int turno = 1;
        Random random = new Random();

        while (guerreiro.estaVivo() && mago.estaVivo()) {


            System.out.println("Turno " + turno);

            System.out.println("Vida do Guerreiro: " + guerreiro.getVida());
            System.out.println("Vida do Mago: " + mago.getVida());


            int quemComeca = random.nextInt(2);

            if (quemComeca == 1) {


                guerreiro.atacar(mago);

                Thread.sleep(1500);


                if (mago.estaVivo()) {

                    if (mago.getVida() <= 30) {
                        mago.curar();
                        System.out.println("O mago curou!");
                    } else {
                        mago.FireBall(guerreiro);
                    }
                }

            } else {


                if (mago.getVida() <= 30) {
                    mago.curar();
                    System.out.println("O mago curou!");
                } else {
                    mago.FireBall(guerreiro);
                }

                Thread.sleep(1500);


                if (guerreiro.estaVivo()) {
                    guerreiro.atacar(mago);
                }
            }

            Thread.sleep(1500);

            turno++;
        }


        System.out.println("FIM DA BATALHA!");

        if (guerreiro.estaVivo()) {
            System.out.println("O Guerreiro " + guerreiro.getNome() + " venceu!");
        } else if (mago.estaVivo()) {
            System.out.println("O Mago " + mago.getNome() + " venceu!");
        } else {
            System.out.println("Os dois foram derrotados!");
        }
    }
}

