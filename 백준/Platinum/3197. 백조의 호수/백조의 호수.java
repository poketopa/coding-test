import java.util.*;
import java.io.*;

public class Main {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int column = Integer.parseInt(st.nextToken());
        int row = Integer.parseInt(st.nextToken());
        char[][] map = new char[column][row];
        int birdY = 0;
        int birdX = 0;
        for(int i=0;i<column;i++){
            String input = br.readLine();
            for(int j=0;j<row;j++){
                map[i][j] = input.charAt(j);
                if(map[i][j] == 'L'){
                    birdY = i;
                    birdX = j;
                }
            }
        }
        int[] y = {1, -1, 0, 0};
        int[] x = {0, 0, 1, -1};
        int count = 0;
        int[][] iceVisited = new int[column][row];
        int[][] birdVisited = new int[column][row];

        Queue<int[]> ice = new LinkedList<>();
        Queue<int[]> now = new LinkedList<>();
        Queue<int[]> next = new LinkedList<>();
        now.add(new int[]{birdY, birdX});
        birdVisited[birdY][birdX] = 1;

        // 첫 얼음 찾기
        for(int i=0;i<column;i++){
            for(int j=0;j<row;j++){
                if(map[i][j] != 'X'){
                    for(int k=0;k<4;k++){
                        int newY = i + y[k];
                        int newX = j + x[k];
                        if(0 <= newY && newY < column
                        && 0 <= newX && newX < row
                        && map[newY][newX] == 'X'
                        && iceVisited[newY][newX] == 0){
                            ice.add(new int[]{newY, newX});
                            iceVisited[newY][newX] = 1;
                        }
                    }
                }
            }
        }

        // 1. 백조 출발 (now -> next)
        while(!ice.isEmpty()){
            while(!now.isEmpty()){
                int[] temp = now.poll();
                if(map[temp[0]][temp[1]] == 'L'&& (temp[0] != birdY && temp[1] != birdX)){
                    System.out.print(count);
                    return;
                }
                for(int k=0;k<4;k++){
                    int newY = temp[0] + y[k];
                    int newX = temp[1] + x[k];
                    if(0 <= newY && newY < column
                            && 0 <= newX && newX < row
                            && birdVisited[newY][newX] == 0){
                        if(map[newY][newX] == 'X'){
                            next.add(new int[]{newY, newX});
                        } else {
                            now.add(new int[]{newY, newX});
                        }
                        birdVisited[newY][newX] = 1;
                    }
                }
            }
            now = next;
            next = new LinkedList<>();

            // 얼음
            int iceSize = ice.size();
            for(int i=0;i<iceSize;i++){
                int[] temp = ice.poll();
                map[temp[0]][temp[1]] = '.';
                for(int k=0;k<4;k++){
                    int newY = temp[0] + y[k];
                    int newX = temp[1] + x[k];
                    if(0 <= newY && newY < column
                            && 0 <= newX && newX < row
                            && map[newY][newX] == 'X'
                            && iceVisited[newY][newX] == 0){
                        ice.add(new int[]{newY, newX});
                        iceVisited[newY][newX] = 1;
                    }
                }
            }
            count++;
        }
        System.out.print(count);
    }
}
