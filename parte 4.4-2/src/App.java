import java.util.*;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) throws Exception {
           List<Persona> personas = Arrays.asList(
                new Persona(1, "Juan"),
                new Persona(2, "Ana"),
                new Persona(3, "Pedro")
        );

        Map<Integer, String> mapa = personas.stream()
                .collect(Collectors.toMap(
                        p -> p.getDni(),
                        p -> p.getNombre()
                ));

        System.out.println("Mapa: " + mapa);
    
    }
}
