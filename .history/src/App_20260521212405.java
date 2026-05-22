import java.util.Scanner;

import robo.RoboInsdustrial;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        RoboInsdustrial[] robos = new RoboInsdustrial[2];
        for(int i = 0; i < 2; i++){
            System.out.println("Digite o nome do seu robô: ");
            String nome = sc.next();

            robos[i] = new RoboInsdustrial(nome);       
        }
        robos[1].setAtaque(200);
        int opt;
        while(robos[0].estaFuncionando() && robos[1].estaFuncionando()){
            System.out.println("Turno de - " + robos[0].getNome());
            robos[0].exibirStatus();
            robos[1].exibirStatus();

            System.out.println("[1] atacar");
            opt = sc.nextInt();

            switch(opt){
                case 1:
                    robos[1].atacar(robos[0].getAtaque());
            }

            if(robos[1].estaFuncionando() == false){
                System.out.flush();
                System.out.println(robos[0].getNome() + " Ganhou!");
            }

            System.out.println("Turno de - " + robos[1].getNome());
            robos[0].exibirStatus();
            robos[1].exibirStatus();

            System.out.println("[1] atacar");
            opt = sc.nextInt();

            switch(opt){
                case 1:
                    robos[0].atacar(robos[1].getAtaque());
            }

            if(robos[0].estaFuncionando() == false){
                System.out.flush();
                System.out.println(robos[1].getNome() + " Ganhou!");
            }
        }
    }
}
