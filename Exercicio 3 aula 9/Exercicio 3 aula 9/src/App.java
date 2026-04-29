//Alexander Rafael Goudet Costa RA 1261949913
//Maior Valoe do Array

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
    
        Scanner sc = new Scanner(System.in);
        int[] array = new int[5];
        int maiorValor = Integer.MIN_VALUE;

        System.out.println("Digite 5 números inteiros:");
       
        for (int i = 0; i < array.length; i++) {
           
            array[i] = sc.nextInt();
         
            if (array[i] > maiorValor) {
           
                maiorValor = array[i];
            }
        }

        System.out.println("O maior valor do array é: " + maiorValor);
        sc.close();
    }
}
