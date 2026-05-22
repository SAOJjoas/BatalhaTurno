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
        int dano = robo.ataque - defesa;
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

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getDefesa() {
        return defesa;
    }

    public void setDefesa(int defesa) {
        this.defesa = defesa;
    }

}
