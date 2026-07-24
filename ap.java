import java.util.*; 
public class ap {
    public static void print_ap(int a,int d, int n){
        for(int i=1;i<=n;i++){
            a=a+d;
            System.out.println("a");


        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number :");
        int num = sc.nextInt();
        print_ap(5,2,num);
}
}
