
import java.util.*;


public class App {
    public static void main(String[] args) throws Exception {
       List<List<String>> datos = Arrays.asList(
                Arrays.asList("Juan", "Maria"),
                Arrays.asList("Ana", "Pedro"),
                Arrays.asList("Lucia", "Carlos")
        );

        long cantidad = datos.stream()
                .flatMap(lista -> lista.stream())
                .filter(nombre -> nombre.length() > 4)
                .count();

        System.out.println("Nombres con más de 4 letras: " + cantidad);
    }
}
