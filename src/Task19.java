import java.util.ArrayDeque;

public class Task19 {
    public static void main(String[] args) {
        ArrayDeque<Integer> d = new ArrayDeque<>();
        d.add(1);
        d.clear();
        System.out.println(d.peek());
        System.out.println(d.isEmpty());
    }
}
