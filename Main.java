class A
{
    void sum(int a, int b)
    {
        System.out.println("Sum = " + (a + b));
    }
    void show()
    {
        System.out.println("Class A");
    }
}
class B extends A
{
    void show()
    {
        System.out.println("Class B");
    }

    void mul(int a, int b)
    {
        System.out.println("Mul = " + (a * b));
    }
}
class Main
{
    public static void main(String args[])
    {
        A obj = new B();   
        obj.sum(10,5);    
        obj.show();        
       
        B ob = (B)obj;     
        ob.mul(10,5);      
    }
}