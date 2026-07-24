import java.util.*;
public class Slising {
    public static int max_cards(int arr[],int k){
        int lsum=0 , rsum=0, maxi=0;
        for(int i=0;i<k;i++){
            lsum=lsum+arr[i];

        }
        maxi=lsum;
        int right= arr.length-1;
        for(int i=k-1;i>=0;i--){
            lsum=lsum-arr[i];
            rsum=rsum+arr[right];
            right--;
            
            maxi=Math.max(maxi,lsum+rsum);

        }
        return maxi;


    }
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]= new int[n];
        int k=sc.nextInt();
        int ans = max_cards(arr, k);
        System.out.println(ans);

    }
    
}
