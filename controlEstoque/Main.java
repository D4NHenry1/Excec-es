package excecoesTreatment.controlEstoque;

public class Main {
    public static void main(String[] args) {

        Product p = new Product("Teclado", 20);

        p.remove(5);
        p.remove(7);
        p.remove(10); // vai lançar exceção aqui (stack trace)
    }
}