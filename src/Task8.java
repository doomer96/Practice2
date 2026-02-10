import java.util.HashSet;

public class Task8 {
    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        HashSet<Integer> b = new HashSet<>();

        a.add(1); a.add(2); a.add(3);
        b.add(1); b.add(2);

        System.out.println(a.containsAll(b));
    }
}
