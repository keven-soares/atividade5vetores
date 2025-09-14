import java.util.Scanner;

public class questao9 {
    public static void main(String[] args) {
        int vetor[] = {2,4,6,8,10};
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite um numero para ser o multiplicador do vetor: ");
        int multiplicador = leitor.nextInt();

        for (int i = 0; i < vetor.length; i++){
            vetor[i] *= multiplicador;
            System.out.println(vetor[i]);
        }
    }
}
