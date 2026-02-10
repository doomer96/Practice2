import java.util.ArrayDeque;

public class Task13 {
    public static void main(String[] args) {
        ArrayDeque<Integer> d = new ArrayDeque<>();
        d.addFirst(1);
        d.addLast(2);
        d.addLast(3);
        System.out.println(d);
    }
}
