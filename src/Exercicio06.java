// Exercicio 6: Duas threads imprimindo nomes 3 vezes
public class Exercicio06 {
    public static void main(String[] args) {
        Runnable r = () -> {
            for (int i = 0; i < 3; i++) {
                System.out.println(Thread.currentThread().getName());
            }
        };
        new Thread(r, "Thread-A").start();
        new Thread(r, "Thread-B").start();
    }
}