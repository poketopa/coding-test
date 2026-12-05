import java.util.*;
import java.io.*;

public class Main {
    static boolean flag = false;
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        int num = Integer.parseInt(br.readLine());
        Map<String, Integer> map = new HashMap<>();
        map.put("STRAWBERRY", 0);
        map.put("BANANA", 0);
        map.put("LIME", 0);
        map.put("PLUM", 0);
        for(int i=0;i<num;i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            String fruit = st.nextToken();
            int temp = Integer.parseInt(st.nextToken());
            map.put(fruit, map.get(fruit) + temp);
        }
        for(int i : map.values()){
            if(i == 5){
                System.out.print("YES");
                return;
            }
        }
        System.out.print("NO");
    }
}


