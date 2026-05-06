import java.util.function.*;


public class App {
    public static void main(String[] args) throws Exception {
        Predicate<Integer> esPar = n -> n % 2 == 0;
        System.out.println("¿10 es par? " + esPar.test(10));

        Function<String, Integer> longitud = texto -> texto.length();
        System.out.println("Longitud: " + longitud.apply("Hola"));

        Consumer<Integer> imprimir = n -> System.out.println("Número: " + n);
        imprimir.accept(5);

        Supplier<Double> aleatorio = () -> Math.random();
        System.out.println("Random: " + aleatorio.get());    }
}
