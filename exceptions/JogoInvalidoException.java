
package exceptions;

public class JogoInvalidoException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public JogoInvalidoException(String mensagem) {
        super(mensagem);
    }
}
