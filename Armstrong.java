import java.util.*;
public class Armstrong 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();
        String s=Integer.toString(number);
        int len=s.length();
        double result=0;



        int dupnum=number;
        while(dupnum>0)
        {
            double num=1;
            int lastdigit=dupnum%10;
            for(int i=1;i<=len;i++)  
            {
                num=num*lastdigit;
            }
            dupnum=dupnum/10;
            
          System.out.println(num);
            result=result+num;
        }

        System.out.println(result);
        
        // int dupnum=number;
        // while(dupnum>0)
        // {
        //     int lastdigit=dupnum%10;
        //     result=result+Math.pow(lastdigit,len);
        //     dupnum=dupnum/10;
        // }
        // if((int)result==number)
        // {
        //     System.out.println(number +" is an Armstrong Number");
        // }
        

      
    }
}
