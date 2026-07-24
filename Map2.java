import java.util.*;
public class Map2 {
    public static void freq(int arr[]) {
        int n=arr.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            int key=arr[i];
            int value=map.getOrDefault(key,0)+1;
            map.put(key, value);
        }
        for(HashMap.Entry<Integer,Integer>st:map.entrySet()) {
            System.out.println(st.getKey()+"  " +st.getValue());

        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        freq(arr);

    }
    
    
}
