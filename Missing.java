import java.util.Scanner;
public class Missing {
    public static int  sissing(int arr[]){
        int n=arr.length+1;
        boolean flag=false;
        for(int i=1;i<n;i++) {
            for(int j=0; j<arr.length;j++){
                if(i==arr[j]){
                    flag=true;
                }

            }
            if(flag==false){

                return arr[i];
            }

        }
        return -1;
    }

     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int ans= sissing(arr);
        System.out.println(ans);
    
}
}
