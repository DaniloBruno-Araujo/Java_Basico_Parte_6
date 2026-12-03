// Exercicio 2: Exibir caminho absoluto, tamanho e ultima modificacao
import java.nio.file.*;
import java.io.IOException;

public class Exercicio02 {
    public static void main(String[] args) throws IOException {
        Path p = Path.of("teste.txt");
        System.out.println("Caminho: " + p.toAbsolutePath());
        System.out.println("Tamanho: " + Files.size(p));
        System.out.println("Modificado: " + Files.getLastModifiedTime(p));
    }
}