import java.util.Random;

public class IguaisAleatorios {
    public static void main(String[] args) {
        Random NumeroAleatorioGerado = new Random();
        int Numero1;
        int Numero2;
        int tentativas = 0;
        do { 
            Numero1 = NumeroAleatorioGerado.nextInt(1000);
            Numero2 = NumeroAleatorioGerado.nextInt(1000);
            tentativas++;
        } while (Numero1 != Numero2);
        if (Numero1 == Numero2) {
            System.out.println("Foram necessárias "  + tentativas + "  tentativas para chegar no número "  + Numero1);
            System.out.println("Feito por Guilherme" );
        }

    
        }

       
    }

