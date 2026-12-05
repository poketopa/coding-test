import java.util.*;
import java.io.*;

public class Main {
    static boolean flag = false;
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        int num = Integer.parseInt(br.readLine());
        for(int testcase = 0;testcase < num; testcase++){
            int input = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            String[] mbti = new String[input];
            for(int i=0;i<input;i++){
                mbti[i] = st.nextToken();
            }
            if(input >= 33){
                System.out.println("0");
                continue;
            }
            int min = Integer.MAX_VALUE;
            for(int i=0;i<input-2;i++){
                for(int j=i+1;j<input-1;j++){
                    for(int k=j+1;k<input;k++){
                        String a = mbti[i];
                        String b = mbti[j];
                        String c = mbti[k];
                        min = Math.min(min, counting(a, b) + counting(b, c) + counting(a, c));
                    }
                }
            }
            System.out.println(min);
        }
    }

    static int counting(String a, String b){
        int count = 0;
        for(int i=0;i<4;i++){
            if(a.charAt(i) != b.charAt(i)){
                count++;
            }
        }
        return count;
    }
}

