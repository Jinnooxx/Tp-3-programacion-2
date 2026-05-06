
import java.util.stream.Stream;

public class App {
    public static void main(String[] args) throws Exception {
        long cantidad = Stream.of(1, 2, 3, 4, 5, 6)
                .filter(n -> n > 3)
                .peek(n -> System.out.println("Pasó: " + n))
                .count();

        System.out.println("Cantidad final: " + cantidad);
    }
}
