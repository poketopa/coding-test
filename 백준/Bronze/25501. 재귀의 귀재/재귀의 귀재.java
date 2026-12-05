import java.util.*;
import java.io.*;

public class Main {
    static boolean flag = false;
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        int input = Integer.parseInt(br.readLine());
        x: for(int testcase = 0;testcase < input;testcase++){
            String temp = br.readLine();
            int count = 1;
            for(int i=0;i<temp.length() / 2;i++){
                if(temp.charAt(i) != temp.charAt(temp.length() - 1 - i)){
                    System.out.println("0 " + count);
                    continue x;
                }
                count++;
            }
            System.out.println("1 " + count);
        }
    }
}

