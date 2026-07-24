import java.util.*;
public class seclargearray {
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
    
    }
    public static int second_large(int arr[]){
        Arrays.sort(arr);
        int n=arr.length;
        int sec=-1;
        int largest=arr[n-1];
        for(int i=n-2;i>=0;i--){
            if(largest!=arr[i]){
                sec=arr[i];
                break;
            }
        }
        return sec;

    }
    //{}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]={10,20,30,20,50};
        //System.out.println("Enter the target:");
       // int target=sc.nextInt();
        int ad=second_large(arr);
        System.out.println(ad);

    }

    



