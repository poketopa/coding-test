import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class Main {
    static int count = 1;
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int column = Integer.parseInt(st.nextToken());
        int row = Integer.parseInt(st.nextToken());

        int startY = 0;
        int startX = 0;
        char[][] map = new char[column][row];
        for(int i=0;i<column;i++){
            String input = br.readLine();
            for(int j=0;j<row;j++){
                map[i][j] = input.charAt(j);
                if(map[i][j] == 'S'){
                    startY = i;
                    startX = j;
                }
            }
        }
        int[][] visited = new int[column][row];
        int[][] waterVisited = new int[column][row];
        Queue<int[]> queue = new LinkedList<>();
        Queue<int[]> waterQueue = new LinkedList<>();
        for(int i=0;i<column;i++){
            for(int j=0;j<row;j++){
                if(map[i][j] == '*'){
                    waterQueue.add(new int[]{i, j});
                    waterVisited[i][j] = 1;
                }
            }
        }
        queue.add(new int[]{startY, startX, 0});
        visited[startY][startX] = 1;

        int[] y = {1, -1, 0, 0};
        int[] x = {0, 0, 1, -1};

        while(!queue.isEmpty()){
            // 물 흐름
            int waterCount = waterQueue.size();
            for(int i=0;i<waterCount;i++){
                int[] temp = waterQueue.poll();
                for(int j=0;j<4;j++){
                    int newY = temp[0] + y[j];
                    int newX = temp[1] + x[j];
                    if(0 <= newY && newY < column
                    && 0 <= newX && newX < row
                    && map[newY][newX] != 'X' && map[newY][newX] != 'D'
                    && waterVisited[newY][newX] == 0) {
                        waterQueue.add(new int[]{newY, newX});
                        waterVisited[newY][newX] = 1;
                    }
                }
            }
            // 고슴도치
            int count = queue.size();
            for(int i=0;i<count;i++){
                int[] temp = queue.poll();
                if(map[temp[0]][temp[1]] == 'D'){
                    System.out.print(temp[2]);
                    return;
                }
                for(int j=0;j<4;j++){
                    int newY = temp[0] + y[j];
                    int newX = temp[1] + x[j];
                    if(0 <= newY && newY < column
                            && 0 <= newX && newX < row
                            && (map[newY][newX] == '.' || map[newY][newX] == 'D')
                            && visited[newY][newX] == 0
                    && waterVisited[newY][newX] == 0) {
                        queue.add(new int[]{newY, newX, temp[2] + 1});
                        visited[newY][newX] = 1;
                    }
                }
            }
        }
        System.out.print("KAKTUS");
    }
}
