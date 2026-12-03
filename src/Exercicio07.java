// Exercicio 7: AtomicInteger incrementando 100 vezes
import java.util.concurrent.atomic.AtomicInteger;

public class Exercicio07 {
    public static void main(String[] args) {
        AtomicInteger count = new AtomicInteger(0);
        for (int i = 0; i < 100; i++) {
            count.incrementAndGet();
        }
        System.out.println("Resultado: " + count.get());
    }
}