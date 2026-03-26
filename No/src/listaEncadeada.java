public class listaEncadeada {

    no inicio;

    public  listaEncadeada () {

    }

    public void inserirNoinicio(int valor) {
        no novoNo = new no(valor);
        novoNo.proximo = inicio;
        inicio = novoNo;
    }

    public void removerInicio() {
        no novoInicio = this.inicio.proximo;
        this.inicio = novoInicio;
    }
}
