// Exercicio 3: Criar pasta dados/alunos
import java.nio.file.*;
import java.io.IOException;

public class Exercicio03 {
    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("dados/alunos"));
        System.out.println("Diretorio criado com sucesso!");
    }
}