import java.util.stream.Stream;


public class App {
    public static void main(String[] args) throws Exception {
        long cantidad = Stream.of(2, 5, 3, 3, 6, 2, 4)
                .distinct()   
                .skip(1)     
                .limit(3)    
                .count();     

        System.out.println("Cantidad de elementos: " + cantidad);
    }
}
