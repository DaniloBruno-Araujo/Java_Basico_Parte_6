// Exercicio 4: Copiar arquivo para pasta backup
import java.nio.file.*;
import java.io.IOException;

public class Exercicio04 {
    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("backup"));
        Files.copy(Path.of("teste.txt"), Path.of("backup/teste.txt"), StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Arquivo copiado.");
    }
}