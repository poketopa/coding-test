import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        int max = Integer.parseInt(br.readLine());
        int number = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < number; i++) {
            set.add(Integer.parseInt(st.nextToken()));
        }

        int[] visited = new int[max + 1];
        Arrays.fill(visited, -1);

        Queue<Integer> queue = new LinkedList<>();
        for(int i : set) {
            queue.add(i);
            visited[i] = 0;
        }

        int min = Integer.MIN_VALUE;
        while(!queue.isEmpty()){
            int temp = queue.poll();
            for(int i=1;i<=max;i<<=1){
                int maskedNumber = temp ^ i;
                if(maskedNumber > max) continue;
                if(visited[maskedNumber] == -1) {
                    queue.add(maskedNumber);
                    visited[maskedNumber] = visited[temp] + 1;
                }
            }
        }

        for(int i=0;i<visited.length;i++){
            min = Math.max(min, visited[i]);
        }
        System.out.print(min);
    }
}
