import java.util.Scanner;

import robo.RoboInsdustrial;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        RoboInsdustrial[] roboInsdustrials = new RoboInsdustrial[2];
        for(int i = 0; i < 2; i++){
            roboInsdustrials[i] = new RoboInsdustrial(null, i, i, i)

            System.out.println("Digite o nome do seu robô: ");
            String nome = sc.next();
            System.out.println("Digite a energia do robô: ");
            int energia = sc.nextInt();
            System.out.println("Digite a forca do robô: ");
            int forca = sc.nextInt();
            System.out.println("Digite a defesa do robô: ");
            int defesa = sc.nextInt();

            
        }
        while(true){
            
        }
    }
}
