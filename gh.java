class Solution {
    public String largestOddNumber(String num) {
        int i;
        int index=-1;
        for(i=num.length()-1;i>=0;i--){
            if((num.charAt(i)- '0')%2==1){
                index = i;
                break;
            }
        }
        if(index==-1){
            return "";
        }
        int j=0;
        while(j<index && num.charAt(j)!='0'){
            j++;

        }
        return num.substring(j,index+1);

        
    }
    public static void main (String []args){
        Scanner sc=new Scanner(System.in);
        String num=sc.nextLine();
        String ans=largestOddNumber(num);
        System.out.println(ans);
    }
}