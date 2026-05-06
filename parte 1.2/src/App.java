import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        List<String> textos = new ArrayList<>();
        textos.add("Java");
        textos.add("Programación");
        textos.add("Hola");
        textos.add("Lambda");

        // Ordenar por longitud usando lambda
        textos.sort((a, b) -> a.length() - b.length());

        System.out.println("Ordenados por longitud:");
        for (String t : textos) {
            System.out.println(t);
        }
    }
}
