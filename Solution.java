import java.util.*;
public class Solution {
    public  static void rearrangeArray(int arr[]) {
        int n=arr.length;
        int pos[]= new int [n/2];
        int neg[]=new int [n/2];
        int p=0;
        int ne=0;
        for(int i=0;i<n;i++){
            if(arr[i]>=0){
                pos[p]=arr[i];
                p++;
            }
            else{
                neg[ne]=arr[i];
                ne++;
            }
        }
        for(int i=0;i<n/2;i++){
            arr[2*i]=pos[i];
            arr[2*i+1]=neg[i];

        }
        
    }
        public static void main(String []args ){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int arr[]= new int[n];
            for (int i=0;i<n;i++){
                arr[i]= sc.nextInt();
            }
            rearrangeArray(arr);
            for(int i=0; i<n; i++){
                System.out.println(arr[i]);
            }
            sc.close();

        }
        
    }