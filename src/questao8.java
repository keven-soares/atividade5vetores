public class questao8 {
    public static void main(String[] args) {
        int vetor[] = {1, 2, 3, 4, 5};
        int vetorContrario[] = new int[vetor.length];
        for (int i = vetor.length-1; i >= 0; i--){
            vetorContrario[vetor.length-1-i] = vetor[i];
            System.out.println(vetor[i]);
        }
    }
}
