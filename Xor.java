  import java.util.*;
  public class Xor{
    public static int Find_single(int arr[]){
        int n=arr.length;
        int ans =0;
        for(int i=0;i<n;i++){
            ans=ans^arr[i];

        }
        return ans;                                            

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int ans=Find_single(arr);
        System.out.println(ans);

    }

    }