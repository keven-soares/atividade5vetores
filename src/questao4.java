import java.util.Scanner;

public class questao4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("digite 6 numeros em sequencia: ");
        int num1 = leitor.nextInt();
        int num2 = leitor.nextInt();
        int num3 = leitor.nextInt();
        int num4 = leitor.nextInt();
        int num5 = leitor.nextInt();
        int num6 = leitor.nextInt();
        int[] numeros = {num1, num2, num3, num4, num5, num6};
        int maior = numeros[0];
        int menor = numeros[0];
        for (int i = 1; i < numeros.length; i++){
            if(numeros[i] > maior){
                maior = numeros[i];
            }if (numeros[i] < menor){
                menor = numeros[i];
            }
        }
        System.out.println("o menor valor é: "+ menor);
        System.out.println("o maior valor é: "+ maior);
    }
}
