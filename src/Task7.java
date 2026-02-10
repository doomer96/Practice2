import java.util.HashSet;

public class Task7 {
    public static void main(String[] args) {
        HashSet<Integer> x = new HashSet<>();
        HashSet<Integer> y = new HashSet<>();

        x.add(1); x.add(2); x.add(3);
        y.add(2); y.add(3);

        x.retainAll(y);
        System.out.println(x);
    }
}
