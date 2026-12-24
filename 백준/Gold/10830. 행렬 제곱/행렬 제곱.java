import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    static int count = 1;
    static final int MOD = 1000;

    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        long b = Long.parseLong(st.nextToken());

        int[][] a = new int[n][n];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                a[i][j] = Integer.parseInt(st.nextToken()) % MOD;
            }
        }

        int[][] answer = power(a, b);
        StringBuilder sb = new StringBuilder();
        for (int[] row : answer) {
            for (int j = 0; j < n; j++) {
                if (j > 0) sb.append(' ');
                sb.append(row[j]);
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }

    static int[][] power(int[][] a, long b) {
        // TODO: multiply를 이용해 a의 b제곱을 반환하기
        if (b == 1) return a;
        int[][] half = power(a, b / 2);
        int[][] result = multiply(half, half);
        return b % 2 == 0 ? result : multiply(result, a);
    }

    // 두 행렬을 곱하고 각 원소를 1000으로 나눈 나머지를 반환한다.
    static int[][] multiply(int[][] x, int[][] y) {
        int n = x.length;
        int[][] result = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    result[i][j] += x[i][k] * y[k][j];
                }
                result[i][j] %= MOD;
            }
        }
        return result;
    }
}
