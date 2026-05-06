
import java.util.stream.Stream;


public class App {
    public static void main(String[] args) throws Exception {
        int suma = Stream.of("Juan", "Maria", "Ana")
                .mapToInt(s -> s.length())
                .sum();

        System.out.println("Suma de letras: " + suma);
    }
}
