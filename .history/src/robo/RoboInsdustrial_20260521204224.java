package robo;

public class RoboInsdustrial {
    private String nome;
    private int energia;
    private int ataque;
    private int defesa;

    public RoboInsdustrial(String nome, int energia, int ataque, int defesa) {
        this.nome = nome;
        this.energia = energia;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    public void atacar(RoboInsdustrial robo){
        int dano = ataque - robo.defesadefesa;
        energia -= dano;
    }

    public void exibirStatus(){
        System.out.println("Nome: " + nome + "\nEnergia: " + energia + "\nAtaque: " + ataque + "\nDefesa: " + defesa);
    }

    public boolean estaFuncionando(){
        boolean funcionando = true;
        if(energia <= 0){
            funcionando = false;
        }
        return funcionando;
    }

}
