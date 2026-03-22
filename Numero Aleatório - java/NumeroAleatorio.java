import java.util.Random;

public class NumeroAleatorio {
    public static void main(String[] args){
        Random numeroAleatorioDecimalGerado = new Random();
        int limiteInferior;
        int limiteSuperior;

        if(args.length == 0){
            System.out.println("ta erradp");
        } else{
            limiteInferior = Integer.parseInt(args[0]);
            limiteSuperior = Integer.parseInt(args[1]);

            int numeroAleatorioInteiroGerado = numeroAleatorioDecimalGerado.nextInt(limiteInferior, limiteSuperior);

            System.out.println("seu numero é " + numeroAleatorioInteiroGerado);
        }
        System.out.println("Criado por Guilherme" );
        
    }

    
}
