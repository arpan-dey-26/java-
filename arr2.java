import java.util.Scanner;
public class arr2 {
    public static int sum(int arr[]) {
        int ans=0;
        for(int a:arr){
        ans=ans+a;
        }
        return ans;
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            System.out.println("Enter the value:");
        int n=sc.nextInt();
    
        int arr[];
        arr = new int[n];
        for(int i=0; i<arr.length;i++){
        
            int a= sc.nextInt();
            arr[i]=a;

        }
        int ans=sum(arr);
        System.out.println(ans);
        }
    }
    

