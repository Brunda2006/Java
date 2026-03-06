import java.util.*;
class cons_overloading
{
    cons_overloading(int a,int b)
    {
       System.out.println("Sum of two integers = " + (a + b));
    }
    cons_overloading(double x,double y)
    {
       System.out.println("Sum of two double = " + (x + y));
    }
    cons_overloading(int p,int q,int r)
    {
        System.out.println("Sum of three integers = " + (p + q + r));
    }
    public static void main(String[] args)
    {
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        cons_overloading o1 = new cons_overloading(a,b);

        System.out.print("Enter two double values: ");
        double x = sc.nextDouble();
        double y = sc.nextDouble();
        cons_overloading o2 = new cons_overloading(x,y);

        System.out.print("Enter three integers: ");
        int p = sc.nextInt();
        int q = sc.nextInt();
        int r = sc.nextInt();
        cons_overloading o3 = new cons_overloading(p,q,r);
    }
}