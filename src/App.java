import java.util.ArrayList;
import java.util.Collections;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduce 10 palabras: ");
        ArrayList<String> palabras = new ArrayList<String>(10);
        for (int i = 0; i < 10; i++) {
            palabras.add(System.console().readLine());
        }

        Collections.sort(palabras);
        System.out.println("Palabras ordenadas: "+ palabras);
    }
}
