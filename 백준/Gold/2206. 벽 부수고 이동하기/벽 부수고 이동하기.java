import java.util.*;
import java.io.*;

public class Main {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int column = Integer.parseInt(st.nextToken());
        int row = Integer.parseInt(st.nextToken());
        int[][][] visited = new int[column][row][2];
        int[][] map = new int[column][row];
        for(int i=0;i<column;i++){
            String input = br.readLine();
            for(int j=0;j<row;j++){
                map[i][j] = input.charAt(j) - '0';
            }
        }
        for(int i=0;i<visited.length;i++){
            for(int j=0;j<visited[0].length;j++){
                visited[i][j][0] = Integer.MAX_VALUE;
                visited[i][j][1] = Integer.MAX_VALUE;
            }
        }

        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{0, 0, 1, 1});
        visited[0][0][0] = 1;

        int[] y = {1, -1, 0, 0};
        int[] x = {0, 0, 1, -1};

        while(!queue.isEmpty()){
            int[] temp = queue.poll();
            for(int i=0;i<4;i++){
                int newY = temp[0] + y[i];
                int newX = temp[1] + x[i];
                if(0 <= newY && newY < column
                && 0 <= newX && newX < row){
                    if(map[newY][newX] == 1 && temp[2] == 1 && visited[newY][newX][1] > temp[3] + 1){
                        queue.add(new int[]{newY, newX, 0, temp[3] + 1});
                        visited[newY][newX][1] = temp[3] + 1;
                    }
                    if(map[newY][newX] == 0 && visited[newY][newX][temp[2]] > temp[3] + 1) {
                        queue.add(new int[]{newY, newX, temp[2], temp[3] + 1});
                        visited[newY][newX][temp[2]] = temp[3] + 1;
                    }
                }
            }
        }

        int answer = Math.min(visited[map.length-1][map[0].length-1][1], visited[map.length-1][map[0].length-1][0]);
        if(answer == Integer.MAX_VALUE) {
            System.out.print("-1");
            return;
        }
        System.out.print(answer);
    }
}
