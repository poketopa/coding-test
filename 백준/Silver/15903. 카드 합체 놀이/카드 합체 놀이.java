import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class Main {
    static int count = 1;
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        PriorityQueue<Long> queue = new PriorityQueue<>();
        for(int i=0;i<n;i++){
            queue.add(Long.parseLong(st.nextToken()));
        }
        for(int i=0;i<m;i++){
            long a = queue.poll();
            long b = queue.poll();
            queue.add(a + b);
            queue.add(a + b);
        }

        long sum = 0;
        for(int i=0;i<n;i++){
            sum += queue.poll();
        }
        System.out.print(sum);
    }
}
