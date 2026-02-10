import java.util.HashSet;

public class Task9 {
    public static void main(String[] args) {
        String s = "java is java fun";
        HashSet<String> set = new HashSet<>();

        for (String w : s.split(" ")) set.add(w);
        System.out.println(set);
    }
}
