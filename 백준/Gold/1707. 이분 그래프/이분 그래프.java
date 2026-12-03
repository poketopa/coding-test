import java.util.*;
import java.io.*;

public class Main {
    static boolean flag = false;
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        int input = Integer.parseInt(br.readLine());
        for(int testcase = 0;testcase<input;testcase++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int V = Integer.parseInt(st.nextToken());
            int E = Integer.parseInt(st.nextToken());
            List<List<Integer>> list = new ArrayList<>();
            for(int i=0;i<=V;i++) list.add(new ArrayList<>());
            for(int i=0;i<E;i++){
                st = new StringTokenizer(br.readLine());
                int to = Integer.parseInt(st.nextToken());
                int from = Integer.parseInt(st.nextToken());
                list.get(to).add(from);
                list.get(from).add(to);
            }
            int[] visited = new int[V + 1];
            flag = false;
            for (int start = 1; start <= V; start++) {
                if (visited[start] != 0) continue;

                visited[start] = 1;
                dfs(visited, list, start);
                if (flag) break;
            }

            if(flag){
                System.out.println("NO");
            } else {
                System.out.println("YES");
            }
        }
    }

    static void dfs(int[] visited, List<List<Integer>> list, int now){
        int color = visited[now];
        for(int i=0;i<list.get(now).size();i++){
            if(visited[list.get(now).get(i)] == color){
                flag = true;
                return;
            }
            if(visited[list.get(now).get(i)] == 0){
                if(color == 1){
                    visited[list.get(now).get(i)] = 2;
                } else {
                    visited[list.get(now).get(i)] = 1;
                }
                dfs(visited, list, list.get(now).get(i));
                if(flag) return;
            }

        }
    }
}
