import java.util.Scanner;
class amstrong
{
    public static void main(String args[])
    {
        int n,rem,s=0;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter value : ");
        n=sc.nextInt();
        int d=(int)Math.log10(n)+1;
        int o=n;
        while(n!=0)
        {
            rem=n%10;
            s=s+(int)(Math.pow(rem,d));
            n=n/10;
        }
        if(s==o)
        {
            System.out.print("It is Amstrong number");
        }
        else{
            System.out.print("It is not a Amstrong number");
        }
    }
}