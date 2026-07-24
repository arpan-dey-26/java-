import java.util.*;

public class max {
public static void max_min(int num){
    int maxi=Integer.MIN_VALUE;
    int min=Integer.MAX_VALUE;
    while (num!=0) { 
    int rem=num%10;
    maxi=Math.max(maxi, rem);
    min=Math.min(min, rem);
    num = num/10;
}
System.out.println(maxi+"  " +min);
}
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number:");
int num = sc.nextInt();
max_min(num);
  
}
}
