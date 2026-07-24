class Node
{
    int data;
    Node left,right;
    Node(int x)
    {
        data=x;
    }
}
class B
{
    static Node remove(Node root,int x)
    {
        if(root==null)
            return null;
        if(x<root.data)
            root.left=remove(root.left,x);

        else if(x>root.data)
            root.right=remove(root.right,x);
        else
        {
            if(root.left==null && root.right==null)
                return null;
            if(root.left==null)
                return root.right;
            if(root.right==null)
                return root.left;
            Node p=root.right;
            while(p.left!=null)
                p=p.left;
            root.data=p.data;
            root.right=remove(root.right,p.data);
        }
        return root;
    }
    static void print(Node root)
    {
        if(root!=null)
        {
            print(root.left);
            System.out.print(root.data+" ");
            print(root.right);
        }
    }
    public static void main(String args[])
    {
        Node root=new Node(40);
        root.left=new Node(20);
        root.right=new Node(60);
        root.left.left=new Node(10);
        root.left.right=new Node(30);
        root.right.left=new Node(50);
        root.right.right=new Node(70);
        System.out.println("Before Delete");
        print(root);
        root=remove(root,20);
        System.out.println();
        System.out.println("After Delete");
        print(root);
    }
}