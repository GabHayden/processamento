import java.util.Scanner;

public class EX02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase;
        int totalVogais =0;
        char[] letra;
        char aux;

        System.out.println("Digite uma frase --> ");
        frase= sc.nextLine();

        letra = frase.toCharArray();

        for (int i = 0; i<letra.length; i++){
            System.out.println(letra[i] + "\t");
        }

        System.out.println();
        for (char c: letra){
            System.out.println(c + "\t");
        }

        frase= frase.toLowerCase();
        for (int i=0; i<frase.length(); i++){
            aux = frase.charAt(i);
            switch (aux){
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    totalVogais++;
            }
        }
        System.out.println("\n total de vogais " + totalVogais);
    }
}
