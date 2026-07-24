
import java.util.*;

public class arr3 {
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
    // System.out.println("Enter the value:");
      //  int n=sc.nextInt();

        //int arr[];
        //arr=new int[n];
        //for(int i=0;i<n;i++) {
          //  arr[i]=sc.nextInt();
        String input= sc.nextInt();
        String a[]= input.split("");
        ArrayList <Integer> ar=new ArrayList<>();
        for(String token:a){
            int num = Integer.parseInt(token);
            ar.add(num);
        }
        }
        for (int i :ar){
            System.out.println(i);
        }
}



