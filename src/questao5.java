public class questao5 {
    public static void main(String[] args) {
        int[] vetor = {2, 5, 8, 10, 15, 18};
        int contadorPar = 0;
        for (int i = 0; i < vetor.length; i++){
           if (vetor[i] % 2 == 0){
               contadorPar += 1;
           }
        }
        System.out.println(contadorPar);
    }
}

