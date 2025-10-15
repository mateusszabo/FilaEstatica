//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Fila fila_1 = new Fila(5);

        fila_1.enfileirar(2);
        fila_1.enfileirar(6);
        fila_1.enfileirar(3);

        fila_1.exibirFila();

        fila_1.desenfileirar();
        fila_1.exibirFila();


    }


}