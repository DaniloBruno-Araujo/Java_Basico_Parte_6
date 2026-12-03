// Exercicio 5: Listar arquivos do diretorio atual
import java.nio.file.*;
import java.io.IOException;

public class Exercicio05 {
    public static void main(String[] args) throws IOException {
        try (var stream = Files.list(Path.of("."))) {
            stream.forEach(System.out::println);
        }
    }
}