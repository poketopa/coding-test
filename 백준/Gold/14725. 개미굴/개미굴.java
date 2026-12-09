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
        Map<String, Map> map = new TreeMap<>();
        for (int testcase = 0; testcase < num; testcase++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int length = Integer.parseInt(st.nextToken());
            Map now = map;
            for(int i=0;i<length;i++){
                String name = st.nextToken();
                if(!now.containsKey(name)){
                    now.put(name, new TreeMap<>());
                }
                now = (Map) now.get(name);
            }
        }
        printTree(map, 0);

    }

    static void printTree(Map<String, Map> map, int depth){
        for(Map.Entry<String, Map> child : map.entrySet()){
            for(int i=0;i<depth;i++){
                System.out.print("--");
            }
            System.out.println(child.getKey());
            printTree(child.getValue(), depth + 1);
        }
    }
}
