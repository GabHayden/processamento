import java.util.Locale;
import java.util.Scanner;

public class Apostila01 {
    public static void main(String[] args) {
        String[] palavra = new String[4];

        LerPalavra(palavra);
        LocalizarPar(palavra);
    }

    public static void LerPalavra(String[] palavra){
        Scanner sc = new Scanner(System.in);
        for (int i=0; i<palavra.length; i++) {
            System.out.println("Palavra --> ");
            palavra[i] = sc.next();

        }
    }

    public static void LocalizarPar(String[]palavra) {
        String inverso;
        for (int j=0;j<palavra.length;j++){
            inverso = inverter(palavra[j]);
            for (int i =0; i< palavra.length;i++){
                if (inverso.equalsIgnoreCase(palavra[i])){
                    System.out.println("(" + inverso + ", " + palavra[i] + ")");
                }
            }
        }
    }

    public static String inverter(String palavra){
        char aux;
        int j = palavra.length() -1;
        char[] letra= palavra.toCharArray();
        for (int i=0; i<letra.length/2; i++){
            aux=letra[i];
            letra[i] = letra[j];
            letra[j] = aux;
            j--;
        }
    }
}
