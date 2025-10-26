import java.util.*;

//0 1 1 2 3 5 8 13 21
public class fibonacciseries 
{
    public static void main(String args[])
    {
        int start=0;
        int intial=1;
        Scanner sc=new Scanner(System.in);
        int range=sc.nextInt();
        System.out.print(start+" "+intial+" ");
        for(int i=1;i<=range-2;i++)
        {
            int result=start+intial;
            System.out.print(result+" ");
            start=intial;
            intial=result;
        }
    }
    
}
