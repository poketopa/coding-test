import java.util.*;
import java.io.*;

public class Main {
    static boolean flag = false;
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        int input = Integer.parseInt(br.readLine());
        int[] dp = new int[100001];
        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 1;
        dp[3] = 2;
        dp[4] = 2;
        dp[5] = 1;
        dp[6] = 2;
        dp[7] = 1;
        for(int i=8;i<=100000;i++){
            int min = Math.min(dp[i-1], dp[i-2]);
            min = Math.min(min, dp[i-5]);
            min = Math.min(min, dp[i-7]);
            dp[i] = min + 1;
        }
        System.out.print(dp[input]);
    }
}


