
import java.io.*;
import java.util.*;

public class Main {

    static int F, S, G, U, D;
    static boolean[] visited;
    static int[] dist;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        F = Integer.parseInt(st.nextToken());
        S = Integer.parseInt(st.nextToken());
        G = Integer.parseInt(st.nextToken());
        U = Integer.parseInt(st.nextToken());
        D = Integer.parseInt(st.nextToken());

        visited = new boolean[F + 1];
        dist = new int[F + 1];

        bfs();
    }

    static void bfs() {
        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(S);
        visited[S] = true;

        while (!queue.isEmpty()) {
            int cur = queue.poll();

            if (cur == G) {
                System.out.println(dist[cur]);
                return;
            }

            int[] nexts = {cur + U, cur - D};

            for (int next : nexts) {
                if (next < 1 || next > F) continue;
                if (visited[next]) continue;

                visited[next] = true;
                dist[next] = dist[cur] + 1;
                queue.offer(next);
            }
        }

        System.out.println("use the stairs");
    }
}
