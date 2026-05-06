import java.util.stream.Stream;
import java.util.Comparator;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Orden natural:");
        Stream.of("Juan", "Maria", "Ana", "Pedro")
                .sorted()
                .forEach(System.out::println);

        System.out.println("\nOrden por longitud:");
        Stream.of("Juan", "Maria", "Ana", "Pedro")
                .sorted((a, b) -> a.length() - b.length())
                .forEach(System.out::println);


        System.out.println("\nOrden por longitud (usando Comparator):");
        Stream.of("Juan", "Maria", "Ana", "Pedro")  
                .sorted(Comparator.comparingInt(String::length))
                .forEach(System.out::println);      
    
    }
}
