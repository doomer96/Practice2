import java.util.ArrayDeque;

public class Task12 {
    public static void main(String[] args) {
        ArrayDeque<String> st = new ArrayDeque<>();
        st.push("A"); st.push("B"); st.push("C");

        while (!st.isEmpty()) System.out.println(st.pop());
    }
}
