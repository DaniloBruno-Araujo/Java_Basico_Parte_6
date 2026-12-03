// Exercicio 10: Mensagem INFO com java.util.logging.Logger
import java.util.logging.Logger;

public class Exercicio10 {
    private static final Logger log = Logger.getLogger(Exercicio10.class.getName());
    public static void main(String[] args) {
        log.info("Aplicacao iniciada com sucesso.");
    }
}