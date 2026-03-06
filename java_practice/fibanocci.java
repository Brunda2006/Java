import java.util.Scanner;
class fibanocci
{
    public static void main(String args[])
    {
        int n,a=0,b=1,i,c,x=0;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter value : ");
        n=sc.nextInt();
       // System.out.print(a+" ");
       // System.out.print(b+" ");
        for(i=3;i<=n;i++)
        {
           c=a+b;
           if(c%2==0)
           {
            x=x+c;
           }
           a=b;
           b=c;
        }
         System.out.print(x);
    }
}