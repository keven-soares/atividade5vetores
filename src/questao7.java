import java.util.Scanner;

public class questao7 {
    public static void main(String[] args) {
        double vetor[] = new double[4];
        Scanner leitor = new Scanner(System.in);
        System.out.println("primeira nota: ");
        vetor[0] = leitor.nextDouble();
        System.out.println("segunda nota: ");
        vetor[1] = leitor.nextDouble();
        System.out.println("terceira nota: ");
        vetor[2] = leitor.nextDouble();
        System.out.println("quarta nota: ");
        vetor[3] = leitor.nextDouble();

        double soma = 0;
        for (int i = 0; i < vetor.length; i++){
            soma += vetor[i];
        }
        double media = soma / vetor.length;

        System.out.println("média: " + media);
    }
}
