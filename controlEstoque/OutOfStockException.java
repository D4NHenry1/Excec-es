package excecoesTreatment.controlEstoque;

public class OutOfStockException extends RuntimeException {
    public OutOfStockException(String product, int stock, int requested) {
        super("Estoque insuficiente do produto '" + product +
              "'. Disponível: " + stock +
              ", solicitado: " + requested);
    }
}