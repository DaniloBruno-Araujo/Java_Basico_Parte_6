// Exercicio 8: Teste JUnit basico para metodo soma
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Exercicio08 {
    int soma(int a, int b) { return a + b; }

    @Test
    void testeSoma() {
        assertEquals(5, soma(2, 3));
    }
}