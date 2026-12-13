import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class Main {
    static int count = 1;
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int R = Integer.parseInt(st.nextToken());

        List<List<Integer>> list = new ArrayList<>();
        for(int i=0;i<=N;i++) list.add(new ArrayList<>());
        for(int i=0;i<M;i++){
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            list.get(from).add(to);
            list.get(to).add(from);
        }

        for(int i=1;i<=N;i++) Collections.sort(list.get(i));

        int[]visited = new int[N + 1];

        dfs(list, R, visited);

        for(int i =1;i<visited.length;i++){
            System.out.println(visited[i]);
        }
    }

    static void dfs(List<List<Integer>> list, int now, int[] visited){
        visited[now] = count++;
        for(int i=0;i<list.get(now).size();i++){
            int num = list.get(now).get(i);
            if(visited[num] != 0) continue;
            dfs(list, num, visited);
        }
    }
}
