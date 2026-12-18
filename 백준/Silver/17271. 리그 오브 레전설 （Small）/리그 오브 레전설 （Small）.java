import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] dp = new int[n + 1];
        dp[0] = 1;
        int mod = 1_000_000_007;

        for (int i = 1; i <= n; i++) {
            dp[i] = (dp[i] + dp[i - 1]) % mod;
            if (i - m >= 0)
                dp[i] = (dp[i] + dp[i - m]) % mod;

        }
        System.out.println(dp[n]);
    }
}
