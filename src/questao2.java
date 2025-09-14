import java.util.Scanner;

public class questao2 {
    public static void main(String[] args) {
        int[] vetor = {5, 15, 25, 35, 45};
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite um numero entre 0 e 4: ");
        int indice = leitor.nextInt();
            System.out.println("o valor escolhido foi: " + vetor[indice]);
    }
}
