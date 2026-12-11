import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class Main {
    static int count = 0;

    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        int num = Integer.parseInt(br.readLine());
        int[] arr = new int[num];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i=0;i<num;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int[] dp = new int[num];
        dp[num-1] = 1;
        for(int i = num-2;i>=0;i--){
            int now = arr[i];
            if(i + now + 1 >= num) {
                dp[i] = 1;
            } else if(now == 0) {
                dp[i] += dp[i+1] + 1;
            } else {
                dp[i] = dp[i + now + 1] + 1;
            }
        }
        for(int i : dp){
            System.out.print(i + " ");
        }
    }
}
