import java.util.*;
public class A
{
    int data;
    A left,right;
    A(int d)
    {
        data=d;
        left=right=null;
    }
    static A insert(A root,int x)
    {
        if(root==null)
            return new A(x);

        if(x<root.data)
            root.left=insert(root.left,x);
        else
            root.right=insert(root.right,x);

        return root;
    }
    static int count(A root)
    {
        if(root==null)
            return 0;

        return 1+count(root.left)+count(root.right);
    }
    static int min(A root)
    {
        while(root.left!=null)
            root=root.left;

        return root.data;
    }
    static int max(A root)
    {
        while(root.right!=null)
            root=root.right;

        return root.data;
    }

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        A root=null;
        int n,i,x;
        System.out.print("Enter number of nodes: ");
        n=sc.nextInt();
        for(i=1;i<=n;i++)
        {
            x=sc.nextInt();
            root=insert(root,x);
        }
        System.out.println("Total Nodes = "+count(root));
        System.out.println("Minimum = "+min(root));
        System.out.println("Maximum = "+max(root));
    }
}