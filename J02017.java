import java.util.*;

public class J02017 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Deque<Integer> st = new ArrayDeque<>();
        for(int i = 0; i < n; ++i) {
            int x = sc.nextInt();
            if(!st.isEmpty() && (st.getLast() + x) % 2 == 0) {
                st.removeLast();
            }else {
                st.addLast(x);
            }
        }
        System.out.println(st.size());
    }
}
