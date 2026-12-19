import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        java.util.ArrayDeque<int[]> stack = new java.util.ArrayDeque<>();
        int answer = 0;

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int type = Integer.parseInt(st.nextToken());
            if (type == 1) {
                int score = Integer.parseInt(st.nextToken());
                int time = Integer.parseInt(st.nextToken());
                stack.push(new int[]{time, score});
            }
            if (!stack.isEmpty()) {
                int[] current = stack.peek();
                current[0]--;
                if (current[0] == 0) {
                    answer += current[1];
                    stack.pop();
                }
            }
        }
        System.out.println(answer);
    }
}
