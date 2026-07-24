import java.util.*;
public class Subarray {
    public static int longest_subarray(int  arr[],int k){
        int n =arr.length;
        HashMap<Integer,Integer>mp=new HashMap<>();
        int psum=0;
        int maxlen=0;
        for(int i=0;i<n;i++){
            psum+=arr[i];
            if(psum==k){
                maxlen=Math.max(maxlen,i+1);
            }
            int rem=psum-k;
            if (mp.containsKey(rem)){
                int len=i-mp.get(rem);
                maxlen=Math.max(maxlen, len);
            }
            mp.put(psum,i);
        }
        return maxlen;

    }
    public static void main(String[] args) {
        int arr[]= {1,2,3,1,1,-1,0,1,1,4,2,3};
        int k=3;
        int len=longest_subarray(arr,k);
        System.out.println(len);
    }
    
}
