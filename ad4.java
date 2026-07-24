import java.util.*;

public class ad4 {
public static int sum_digits(int num){
    int sum=0;
while(num!=0){
    int rem=num%10;
    sum = sum+rem;
    num = num/10;
}
return sum;
}
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number:");
int num = sc.nextInt();
int ans=sum_digits(num);
System.out.println(ans+ "  is the final result " ); 
  
}
}
