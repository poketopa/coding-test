import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    static int count = 1;

    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        int input = Integer.parseInt(br.readLine());
        String temp = br.readLine();
        int[] arr = new int[input];
        for (int i = 0; i < input; i++) {
            arr[i] = temp.charAt(i) - '0';
        }
        if (input < 3) {
            System.out.print("1");
            return;
        }
        int[] dp = new int[input + 1];
        Arrays.fill(dp, input + 1);
        dp[0] = 0;
        for (int i = 1; i <= input; i++) {
            int now = 0, pow = 1;
            for (int k = 1; k <= 3 && k <= i; k++) {
                now += arr[i - k] * pow;
                if (arr[i - k] != 0 && now <= 641) {
                    dp[i] = Math.min(dp[i], dp[i - k] + 1);
                }
                pow *= 10;
            }
        }
        System.out.print(dp[input]);
    }
}
