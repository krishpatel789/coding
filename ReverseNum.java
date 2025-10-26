import java.util.*;
public class ReverseNum 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int dupnum=num;
        int rev=0;
        while(dupnum>0)
        {
            int lastdigit=dupnum%10;
            rev=rev*10+lastdigit;
            dupnum=dupnum/10;
        }
        if(num==rev) System.out.println(rev + " is a palindrome number");
    }
}
