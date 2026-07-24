import java.util.Scanner;

public class pali {
    public static boolean is_palim(int n){
        int num=n;
        int rev=0;
    while (num!=0) { 
    int rem=num%10;
    rev = rev*10+rem;
    num = num/10;
}
if (rev==num){
    return true;
}
else{
    return false;
}
}
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number:");
int num = sc.nextInt();
if(is_palim(num)){
    System.out.println("palindrome");
}
else{
    System.out.println("not palindrome");
}
  
}

    
}
