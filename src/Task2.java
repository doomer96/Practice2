import java.util.HashSet;

public class Task2 {
    static HashSet<String> allowed = new HashSet<>();

    static boolean isAllowed(String name) {
        return allowed.contains(name);
    }

    public static void main(String[] args) {
        allowed.add("Alice");
        allowed.add("Bob");
        System.out.println(isAllowed("Alice"));
        System.out.println(isAllowed("Eve"));
    }
}
