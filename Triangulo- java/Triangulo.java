public class Triangulo {
    public static void main(String[] args){
        if (args.length == 0) {
            System.out.println("Você precisa digitar um número");
        } 
        int n = Integer.parseInt(args[0]);
        if (n < 0) {
            System.out.println("Insira um número inteiro positivo!");
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();

              System.out.println("Criado por Guilherme" );
        }
    }
}
