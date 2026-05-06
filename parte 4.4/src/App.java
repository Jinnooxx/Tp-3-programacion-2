import java.util.*;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) {

        List<Integer> lista = Arrays.asList(1, 2, 2, 3, 4, 4, 5);

        List<Integer> sinDuplicados = lista.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Lista sin duplicados: " + sinDuplicados);
    }
}