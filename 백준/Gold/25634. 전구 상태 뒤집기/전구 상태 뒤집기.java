import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        int num = Integer.parseInt(br.readLine());
        int[][] bulb = new int[num][2];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i=0;i<num;i++) bulb[i][1] = Integer.parseInt(st.nextToken());
        int[] flash = new int[num];
        st = new StringTokenizer(br.readLine());
        for(int i=0;i<num;i++) flash[i] = Integer.parseInt(st.nextToken());
        int[][] dp = new int[num][3];
        // 1: 뒤집음, 2: 뒤집고 있음, 3: 안 뒤집음

        dp[0][0] = bulb[0][(flash[0] + 1) % 2];
        dp[0][1] = bulb[0][(flash[0] + 1) % 2];
        dp[0][2] = bulb[0][flash[0]];
        for(int i=1;i<num;i++){
            // 뒤집음 끝남
            dp[i][0] = Math.max(dp[i-1][0], dp[i-1][1]) + bulb[i][flash[i]];
            // 뒤집는 중
            dp[i][1] = Math.max(dp[i-1][1], dp[i-1][2]) + bulb[i][(flash[i] + 1) % 2];
            // 안 뒤집음
            dp[i][2] = dp[i-1][2] + bulb[i][flash[i]];
        }
        System.out.print(Math.max(dp[num-1][0], dp[num-1][1]));
    }
}
