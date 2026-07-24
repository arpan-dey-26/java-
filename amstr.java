import java.util.*;
public class amstr {
    public static boolean is_ams(int num){
        int n=num;
        int count=0;
        while(n!=0){
            count++;
            n=n/10;
        }
        int sum=0;
        n=num;
        while(n!=0){
            int rem=n%10;
            sum+=Math.pow(rem, count);
            n=n/10;
        }
        if(num==sum){
            return true;

        }
        else{
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number :");
        int num = sc.nextInt();
        if(is_ams(num))
        {
            System.out.println("yes its amstrong");
        }
        else{
            System.out.println("its not amstrong");
        }
    }
    
}
