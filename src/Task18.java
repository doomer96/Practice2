import java.util.ArrayDeque;

public class Task18 {
    public static void main(String[] args) {
        ArrayDeque<Integer> d = new ArrayDeque<>();
        d.add(1);
        System.out.println(d.size());
        d.poll();
        System.out.println(d.isEmpty());
    }
}
