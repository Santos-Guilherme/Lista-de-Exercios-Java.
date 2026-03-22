public class Caracteres {
    public static void main(String[] args) {
       char[] caracteres = new char[256];
       for (int i = 0; i < 256; i++) {
           caracteres[i] = (char) i;
       }
       for (int i = 0; i < 256; i++) {
           System.out.println("[" + i + " = "  + (char) i +  "]");
           
       }
       System.out.println("Criado por Guilherme" );
}


}