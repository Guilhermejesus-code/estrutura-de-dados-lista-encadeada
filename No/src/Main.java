//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        listaEncadeada lista = new listaEncadeada();
        lista.inserirNoinicio(1000);
        lista.inserirNoinicio(4);
        lista.inserirNoinicio(3);
        lista.inserirNoinicio(2);
        lista.inserirNoinicio(1);
        lista.removerInicio();
        System.out.println(lista.inicio);
    }
}