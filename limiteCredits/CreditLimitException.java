package excecoesTreatment.limiteCredits;

public class CreditLimitException extends Exception {
    public CreditLimitException(int max, int requested) {
        super("Limite de créditos excedido! Máximo permitido: " 
              + max + ", solicitado: " + requested);
    }
}