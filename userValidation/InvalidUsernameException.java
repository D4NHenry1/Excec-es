package excecoesTreatment.userValidation;

public class InvalidUsernameException extends Exception {
     public InvalidUsernameException() {
        super("Nome inválido: deve ter pelo menos 5 caracteres.");
    }
}
