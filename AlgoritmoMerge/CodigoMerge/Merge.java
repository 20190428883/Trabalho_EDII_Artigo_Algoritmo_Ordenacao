public class Merge {

    // Método público para iniciar a ordenação
    public void ordenar(int[] lista, int inicio, int fim) {
        if (inicio < fim) {
            int meio = (inicio + fim) / 2;
            
            // Divide o array
            this.ordenar(lista, inicio, meio);
            this.ordenar(lista, meio + 1, fim);
            
            // Conquista: junta as duas partes
            this.intercalar(lista, inicio, meio, fim);
        }
    }

    // Método privado para intercalar (merge) as partes
    private void intercalar(int[] lista, int inicio, int meio, int fim) {
        int tamanhoEsq = meio - inicio + 1;
        int tamanhoDir = fim - meio;

        // Criando arrays temporários
        int[] esquerda = new int[tamanhoEsq];
        int[] direita = new int[tamanhoDir];

        // Copiando dados para os arrays temporários
        for (int i = 0; i < tamanhoEsq; i++) {
            esquerda[i] = lista[inicio + i];
        }
        for (int j = 0; j < tamanhoDir; j++) {
            direita[j] = lista[meio + 1 + j];
        }

        // Índices para percorrer os arrays
        int i = 0;
        int j = 0;
        int k = inicio;

        // Mesclando os arrays temporários de volta no array original
        while (i < tamanhoEsq && j < tamanhoDir) {
            if (esquerda[i] <= direita[j]) {
                lista[k] = esquerda[i];
                i++;
            } else {
                lista[k] = direita[j];
                j++;
            }
            k++;
        }

        // Copia os elementos restantes da esquerda (se houver)
        while (i < tamanhoEsq) {
            lista[k] = esquerda[i];
            i++;
            k++;
        }

        // Copia os elementos restantes da direita (se houver)
        while (j < tamanhoDir) {
            lista[k] = direita[j];
            j++;
            k++;
        }
    }

    // Programa principal
    
}