public class Personagem{
    
    private String nome;
    public static void main(String[] args){
    Personagem personagem = new Personagem(args[0]);
        System.out.println("O nome do seu personagem é " + personagem.getNome());

        System.out.println("Criado por Guilherme" );
        
    }
    public String getNome(){
        return this.nome;
    }

    public Personagem(String nome){
        this.nome = nome;
    }

}
