import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        int input = Integer.parseInt(br.readLine());
        Deque<Object[]> deque = new ArrayDeque<>();
        int count = 0;
        for(int i=0;i<input;i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int num = Integer.parseInt(st.nextToken());
            String temp = num == 3 ? null : st.nextToken();

            if(num == 1){
                deque.addLast(new Object[]{temp, count});
            }
            else if(num == 2){
                deque.addFirst(new Object[]{temp, count});
            }
            else if (!deque.isEmpty()) {
                if((int)deque.peekFirst()[1] > (int)deque.peekLast()[1]){
                    deque.pollFirst();
                } else {
                    deque.pollLast();
                }
            }
            count++;
        }

        StringBuilder sb = new StringBuilder();
        for (Object[] block : deque) sb.append((String) block[0]);
        System.out.println(sb.length() == 0 ? "0" : sb.toString());

    }
}
