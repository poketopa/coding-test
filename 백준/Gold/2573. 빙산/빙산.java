import java.util.*;
import java.io.*;

public class Main {
    static boolean flag = false;
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int column = Integer.parseInt(st.nextToken());
        int row = Integer.parseInt(st.nextToken());

        int time = 0;
        int[][] map = new int[column][row];
        for(int i=0;i<column;i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0;j<row;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int[] y = {1, -1, 0, 0};
        int[] x = {0, 0, 1, -1};

        while(true){
            time++;
            List<int[]> list = new ArrayList<>();
            for(int i=1;i<column-1;i++){
                for(int j=1;j<row-1;j++){
                    if(map[i][j] != 0) {
                        int count = 0;
                        for(int k=0;k<4;k++){
                            if(map[i + y[k]][j+ x[k]] == 0){
                                count++;
                            }
                        }
                        list.add(new int[]{i, j, count});
                    }
                }
            }
            if(list.isEmpty()) break;

            for(int[] i : list){
                int iceY = i[0];
                int iceX = i[1];
                int water = i[2];
                if(map[iceY][iceX] < water){
                    map[iceY][iceX] = 0;
                } else {
                    map[iceY][iceX] -= water;
                }
            }

            Queue<int[]> queue = new LinkedList<>();
            int[][] visited = new int[column][row];
            int count = 0;
            for(int i=1;i<column-1;i++){
                for(int j=1;j<row-1;j++){
                    if(map[i][j] != 0 && visited[i][j] == 0){
                        if(count == 1){
                            System.out.println(time);
                            return;
                        }
                        count++;
                        queue.add(new int[]{i, j});
                        visited[i][j] = 1;
                        while(!queue.isEmpty()){
                            int[] temp = queue.poll();
                            for(int k=0;k<4;k++){
                                int newY = temp[0] + y[k];
                                int newX = temp[1] + x[k];
                                if(map[newY][newX] != 0
                                        && visited[newY][newX] == 0){
                                    queue.add(new int[]{newY, newX});
                                    visited[newY][newX] = 1;
                                }
                            }
                        }
                    }
                }
            }
        }


        System.out.print("0");
    }
}

