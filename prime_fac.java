import java.util.*;
public class prime_fac {
    public static boolean is_prime(int num){
        if(num<=1){
            return false;
        }
        for(int i=2;i<num;i++){
            if(num%i==0){
                return false;
            }
            

        }
        return true;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the prime factor number:");
        int num= sc.nextInt();
        System.out.println("prime factors are:");
        for(int i=2;i<=num;i++){
            if(num%i==0){
                if(is_prime(i)){
            System.out.println(i);
        }

            }
        }
        
    }
    
    
}
