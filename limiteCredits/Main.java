package excecoesTreatment.limiteCredits;

public class Main {
    public static void main(String[] args) {
        estudante s = new estudante("João");

        int[] turmas = {10, 15, 8, 5};

        for (int c : turmas) {
            try {
                s.matriculado(c);
            } catch (CreditLimitException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}