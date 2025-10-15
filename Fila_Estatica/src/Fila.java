public class Fila {

    private int[] fila;
    private final int capacidade;
    private int primeiro;
    private int ultimo;
    private int tamanho;

    public Fila(int capacidade) {
        this.fila = new int[capacidade];
        this.capacidade = capacidade;
        this.primeiro = 0;
        this.ultimo = -1;
        this.tamanho = 0;
    }

    public void enfileirar(int elemento){
        if(tamanho == capacidade){
            System.out.println("A fila está cheia ");
        } else {
            System.out.println("O elemento " + elemento + " foi adicionado");
            tamanho = tamanho + 1;
            ultimo = (ultimo + 1) % capacidade;
            fila[ultimo] = elemento;
        }
    }

    public void desenfileirar(){
        if(tamanho == 0){
            System.out.println("A fila está vazia");
        } else {
            System.out.println("O elemento " + fila[primeiro] + " foi removido");
            primeiro = (primeiro + 1) % capacidade;
            tamanho = tamanho - 1;
        }
    }

    public void exibirFila(){
        if(tamanho == 0){
            System.out.println("A fila está vazia");
        } else {

            for(int i=0; i<tamanho; i++){
                System.out.print(fila[(primeiro+ i ) % capacidade] + " ");
            }
            System.out.println(" ");
        }


    }


}
