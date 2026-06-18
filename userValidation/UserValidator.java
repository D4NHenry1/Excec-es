package excecoesTreatment.userValidation;

public class UserValidator {

    public static void validate(String username, String password)
            throws InvalidUsernameException, WeakPasswordException {

        if (username.length() < 5) {
            throw new InvalidUsernameException();
        }

        if (password.length() < 8) {
            throw new WeakPasswordException("Senha fraca: deve ter pelo menos 8 caracteres.");
        }

        if (!password.matches(".*\\d.*")) {
            throw new WeakPasswordException("Senha fraca: deve conter pelo menos um dígito.");
        }

        System.out.println("Usuário válido: " + username);
    }
}