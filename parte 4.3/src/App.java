import java.util.Optional;
import java.util.stream.Stream;

public class App {
    public static void main(String[] args) {

        Optional<Integer> suma = Stream.of(1, 2, 3, 4, 5)
                .reduce((a, b) -> a + b);

        System.out.println("Suma total: " + suma.get());
    }
}
