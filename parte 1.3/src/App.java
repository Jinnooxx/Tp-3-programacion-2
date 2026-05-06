
import java.util.function.*;

public class App {
    public static void main(String[] args) throws Exception {
        
        IntPredicate esPar = n -> n % 2 == 0;
        System.out.println("¿8 es par? " + esPar.test(8));

        ToIntFunction<String> longitud = texto -> texto.length();
        System.out.println("Longitud: " + longitud.applyAsInt("Lambda"));
    }
}
