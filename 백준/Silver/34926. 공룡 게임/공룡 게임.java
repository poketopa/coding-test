import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        String map = br.readLine();

        int[] dp = new int[n + 1];
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            if(map.charAt(i-1) == '#') continue;
            if (dp[i - 1] == 1 || (i - k >= 1 && dp[i - k] == 1)) {
                dp[i] = 1;
            }
        }
        System.out.println(dp[n] == 1 ? "YES" : "NO");
    }
}
