import java.util.Scanner;
public class Prime 
{   

    public static boolean isPrime(int num)
    {
        boolean flag=true;
        if(num<=1){   return false;}
     
        for(int i=2;i<=Math.sqrt(num);i++)
        {
            if(num%i==0)
            {
                flag=false;
                break;
            }
        }
        return flag;
    }


     public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();
        for(int i=2;i<=number;i++)
        {
            if(isPrime(i))
            {
                System.out.print(i+" ");
            }
        }
    }
    
}

