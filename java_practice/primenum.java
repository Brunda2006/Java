import java.io.*;
class primenum
{
  public static void main(String args[])
  {
    int n=50,c=0,i,j;
    for(i=2;i<=n;i++)
    {
        c=0;
        for(j=1;j<=i;j++)
        {
        if(i%j==0)
        {
            c++;
        }
    }
    if(c==2)
    {
        System.out.print(i +" ");
    }
    }
  }
}