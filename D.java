import java.util.*;
class X
{
 int a,b;
 X(int p,int q) {
  a=p;
  b=q;
 }
 X(X r)
 {
  a=r.a;
  b=r.b;
 }
 void show()
 {
  System.out.println(a+" "+b);
 }
}
class D
{
 public static void main(String args[])
 {
  X ob1=new X(2,4);
  X ob2=new X(ob1);
  ob1.show();
  ob2.show();
 }
}