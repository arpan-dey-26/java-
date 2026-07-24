import java.util.Scanner;
public class prime {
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
        System.out.println("enter the number :");
        int num = sc.nextInt();
        if(is_prime(num)){
            System.out.println("Prime number");
        }
        else{
            System.out.println("not prime number");
        }
    }

}

    
