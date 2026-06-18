package excecoesTreatment.userValidation;

public class Main {
    public static void main(String[] args) {

        String[][] users = {
                {"weri", "12345678"},
                {"tome", "abcde"},
                {"lobo pidao", "abcdefg1"},
                {"lobohomem", "abcdefg"}
        };

        for (String[] u : users) {
            try {
                UserValidator.validate(u[0], u[1]);
            } catch (InvalidUsernameException | WeakPasswordException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
}