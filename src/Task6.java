import java.util.HashSet;

public class Task6 {
    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        HashSet<Integer> b = new HashSet<>();

        a.add(1); a.add(2); a.add(3);
        b.add(2);

        a.removeAll(b);
        System.out.println(a);
    }
}
