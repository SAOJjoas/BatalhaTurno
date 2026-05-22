import java.util.Scanner;

import robo.RoboInsdustrial;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        RoboInsdustrial[] robos = new RoboInsdustrial[2];
        for(int i = 0; i < 2; i++){
            System.out.println("Digite o nome do seu robô: ");
            String nome = sc.next();
            System.out.println("Digite a energia do robô: ");
            int energia = sc.nextInt();
            System.out.println("Digite a forca do robô: ");
            int forca = sc.nextInt();
            System.out.println("Digite a defesa do robô: ");
            int defesa = sc.nextInt();

            robos[i] = new RoboInsdustrial(nome, energia, forca, defesa);       
        }
        int opt
        while(true){
            System.out.println("Turno de - ");
            robos[0].exibirStatus();

            System.out.println("[1] atacar");
            int opt = sc.nextInt();

            switch(opt){
                case 1:
                    robos[1].atacar(robos[0]);
            }

            System.out.println("Turno de - ");
            robos[1].exibirStatus();

            System.out.println("[1] atacar");
            int opt = sc.nextInt();

            switch(opt){
                case 1:
                    robos[1].atacar(robos[0]);
            }

        }
    }
}
