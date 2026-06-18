package excecoesTreatment.limiteCredits;

public class estudante {
    private String name;
    private int credits;

    public estudante(String name) {
        this.name = name;
        this.credits = 0;
    }

    public void matriculado(int newCredits) throws CreditLimitException {
        int max = 30;
        int total = this.credits + newCredits;

        if (total > max) {
            throw new CreditLimitException(max, total);
        }

        this.credits = total;
        System.out.println(name + " matriculado em " + newCredits + " créditos. Total: " + credits);
    }

    public int getCredits() {
        return credits;
    }
}