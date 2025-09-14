import java.util.Scanner;

public class questao6 {
    public static void main(String[] args) {
        int[] vetor = {4, 8, 15, 16, 23, 42};
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite um numero para ver se ele está presente no vetor: ");
        int variavel = leitor.nextInt();
        boolean encontrado = false;
        for (int i = 0; i < vetor.length; i++) {
            if (variavel == vetor[i]) {
                System.out.println("numero encontrado");
                encontrado = true;
                break;
            }
        }if(!encontrado){
            System.out.println("número não encontrado");
        }
    }
}

