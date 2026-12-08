import java.util.*;
import java.io.*;

public class Main {
    static int count = 0;
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[] visited = new int[N + 1];

        List<List<Integer>> parentList = new ArrayList<>();
        List<List<Integer>> childList = new ArrayList<>();

        for(int i=0;i<=N;i++){
            parentList.add(new ArrayList<>());
            childList.add(new ArrayList<>());
        }

        for(int i=0;i<M;i++){
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            parentList.get(from).add(to);
            childList.get(to).add(from);
        }

        int answer = 0;

        for(int i=1;i<=N;i++){
            count = 0;

            visited[i] = 1;
            dfs(parentList, i, visited);
            Arrays.fill(visited, 0);
            visited[i] = 1;
            dfs(childList, i, visited);
            Arrays.fill(visited, 0);

            if(count == N - 1){
                answer++;
            }
        }
        System.out.print(answer);
    }

    static void dfs(List<List<Integer>> list, int now, int[] visited){
        for(int i=0;i<list.get(now).size();i++){
            if(visited[list.get(now).get(i)] == 1) continue;
            visited[list.get(now).get(i)] = 1;
            count++;
            dfs(list, list.get(now).get(i), visited);
        }
    }
}

