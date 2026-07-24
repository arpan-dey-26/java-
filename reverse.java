import java.util.*;
public class reverse {
    public static void reverse_array(int arr[]){
        int n=arr.length;
        int st=0;
        int en=n-1;
        while(st<en){
            int temp=arr[st];
            arr[st]=arr[en];
            arr[en]=temp;
            st++;
            en--;
        }
    }
   
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       
       int n=sc.nextInt();
       int arr[]= new int[n];
       for (int i=0;i<n;i++){
        int temp=sc.nextInt();
        arr[i]=temp;
       }
         reverse_array(arr);
        for(int a:arr){
            System.out.print( " "+a);
        }
      
       }

    }

    


    

