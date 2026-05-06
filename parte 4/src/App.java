import java.util.stream.Stream;

public class App {
    public static void main(String[] args) throws Exception {
        boolean alguno = Stream.of(2, 5, 7, 3, 6, 2, 3)
                .anyMatch(n -> n > 5);

        boolean todos = Stream.of(2, 5, 7, 3, 6, 2, 3)
                .allMatch(n -> n > 1);

        boolean ninguno = Stream.of(2, 5, 7, 3, 6, 2, 3)
                .noneMatch(n -> n < 0);

        System.out.println("Alguno > 5: " + alguno);
        System.out.println("Todos > 1: " + todos);
        System.out.println("Ninguno < 0: " + ninguno);

    }
}
