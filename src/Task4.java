import java.util.HashSet;

public class Task4 {
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");

        boolean removed = names.remove("Bob");
        System.out.println(removed);
        System.out.println(names);
    }
}
