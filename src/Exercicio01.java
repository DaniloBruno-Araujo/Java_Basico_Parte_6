// Exercicio 1: Escrever e ler arquivo com Files.writeString e Files.readString
import java.nio.file.*;
import java.io.IOException;

public class Exercicio01 {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("teste.txt");
        Files.writeString(path, "Ola Java!");
        String texto = Files.readString(path);
        System.out.println(texto);
    }
}