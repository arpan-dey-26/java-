class A
{
 static void test(int a)
 {
  System.out.println(a);
 }
 static void test(int a,int b)
 {
  System.out.println(a+b);
 }

 void show()
 {
  System.out.println("class A");
 }
}
class B extends A
{
 void show()
 {
  System.out.println("class B");
 }
}
class E
{
 public static void main(String args[])
 {
  A.test(5);
  A.test(3,7);
  B x=new B();
  x.show();
 }
}