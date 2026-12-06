import java.util.*;
import java.io.*;

public class Main {
    static boolean flag = false;
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        int input = Integer.parseInt(br.readLine());
        int[] number = new int[input];
        int[] left = new int[input];
        int[] right = new int[input];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i=0;i<input;i++){
            number[i] = Integer.parseInt(st.nextToken());
            left[i] = number[i];
            right[i] = number[i];
        }
        for(int i=1;i<input;i++){
            left[i] += left[i-1];
            right[input - 1 - i] += right[input - i];
        }
        // 벌 벌 벌통
        // 왼쪽 벌, 오른쪽 벌통은 고정
        // 하나씩 확인
        int max = Integer.MIN_VALUE;
        for(int i=1;i<input-1;i++){
            max = Math.max(max, right[i] - (2*number[i]));
        }
        int a = max + right[1];
        // 벌 벌통 벌
        // 경우 1개임
        int b = -1;
        for(int i=1;i<input-1;i++){
            b = Math.max(b, right[0] - number[0] - number[input-1] + number[i]);
        }
        // 벌 벌 벌통
        max = Integer.MIN_VALUE;
        for(int i=input-2;i> 0;i--){
            max = Math.max(max, left[i] - (2 * number[i]));
        }
        int c = max + left[input - 2];
        System.out.print(Math.max(Math.max(a, b), c));
    }
}

