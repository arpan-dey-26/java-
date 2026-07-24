import java.util.*;
public class largelearray {
    public static int searching(int arr[],int target) 
    { 
        int index=-1;
        for(int i=0;i<arr.length;i++){//traverse the array
            if(target==arr[i]){ //it checks the index nuber of the user given target
                return i;
            }
        }
        return index; //if given target number are not there then return -1
    }
    public static int largest(int arr[]){
        int large = Integer.MIN_VALUE;
        for(int a :arr){
            if(large<a){
                large =a;
            }
        }
        return large ;
    }
    //{}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]={10,20,30,20,50};
        //System.out.println("Enter the target:");
       // int target=sc.nextInt();
        int ad=largest(arr);
        System.out.println(ad);

    }

    
}

