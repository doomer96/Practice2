import java.util.ArrayDeque;

public class Task17 {
    public static void main(String[] args) {
        ArrayDeque<String> d = new ArrayDeque<>();
        d.add("a"); d.add("b"); d.add("b"); d.add("a");

        d.removeFirstOccurrence("b");
        d.removeLastOccurrence("a");
        System.out.println(d);
    }
}
