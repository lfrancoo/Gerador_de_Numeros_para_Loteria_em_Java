public class GeradorLoteria {

    private static final int QUANTIDADE_NUMEROS = 6;
    private static final int LIMITE_MINIMO = 1;
    private static final int LIMITE_MAXIMO = 60;

    public static void main(String[] args) {
        System.out.println("--- Gerador de Números para Loteria (Array Primitivo) ---");


        int[] aposta = new int[QUANTIDADE_NUMEROS];
        int numerosGerados = 0;


        while (numerosGerados < QUANTIDADE_NUMEROS) {

            int novoNumero = LIMITE_MINIMO + (int) (Math.random() * (LIMITE_MAXIMO - LIMITE_MINIMO + 1));

            if (!contemNumero(aposta, numerosGerados, novoNumero)) {
                // Se o número for único, ele é adicionado ao array
                aposta[numerosGerados] = novoNumero;
                numerosGerados++; // Incrementa o contador de números válidos
            }
            // Se for duplicado, o loop tenta gerar outro número na próxima iteração
        }

        ordenarArray(aposta);

        System.out.println("\nSeu Jogo da Sorte (" + QUANTIDADE_NUMEROS + " números):");
        System.out.print("[ ");
        for (int i = 0; i < aposta.length; i++) {
            System.out.print(aposta[i] + (i < aposta.length - 1 ? ", " : " "));
        }
        System.out.println("]");
        System.out.println("\nBoa Sorte!");
    }

    /*
     Verifica se um número já existe no array (apenas até a posição 'limite').
    */

    private static boolean contemNumero(int[] array, int limite, int numero) {
        for (int i = 0; i < limite; i++) {
            if (array[i] == numero) {
                return true; // Duplicidade encontrada
            }
        }
        return false; // Número único
    }

    /*
    Bubble sort
     */
    private static void ordenarArray(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Troca array[j] e array[j+1]
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
}