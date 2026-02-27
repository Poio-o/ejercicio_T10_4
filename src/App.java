
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<String> words = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            words.add(System.console().readLine("Añade una palabra: (" + (i + 1) + "): "));
        }
        words.sort(null);
        System.out.println(words);
    }
}