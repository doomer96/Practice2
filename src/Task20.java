import java.util.ArrayDeque;

public class Task20 {
    public static void main(String[] args) {
        String s = "level";
        ArrayDeque<Character> d = new ArrayDeque<>();

        for (char c : s.toCharArray()) d.add(c);

        boolean ok = true;
        while (d.size() > 1) {
            if (!d.pollFirst().equals(d.pollLast())) {
                ok = false;
                break;
            }
        }
        System.out.println(ok);
    }
}
