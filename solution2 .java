import java.util.*;
class Solution2{
public static String longes_CommonPrefix(String arr[]) {
    StringBuffer ans=new StringBuffer();
    int n=arr.length;
    Arrays.sort(arr);
    String first=arr[0];
    String last= arr[n-1];
    for (int i=0;i<Math.min(first.length(),last.length());i++){
        if(first.charAt(i)!= last.charAt(i)){
            return ans.toString();
        }
        ans.append(first.chatAt(i));
    }
    return ans.toString();

        
    }
    public static void main (String []args){
        Scanner sc=new Scanner (System.in);
        int n= sc.nextInt();
        String arr[]= new String[n];
        sc.nextLine();
        for (int i = 0; i<n;i++){
            arr[i]=sc.nextLine();

        }
        String ans = longest_CommonPrefix(arr);
        System.out.println(ans);
        sc.close();
    }
}


