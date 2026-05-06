import java.util.stream.Stream;


public class App {
    public static void main(String[] args) throws Exception {
        
        Stream.of("Juan", "Maria", "Ana")
                .map(s -> s.toUpperCase())
                .forEach(System.out::println);
    }
}
