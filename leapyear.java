import java.util.*;
public class leapyear {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int inp=sc.nextInt();
        if(inp%4==0 && inp%100!=0 || inp%400==0)
        {
            System.out.println(inp+" is a leap year");
        }
        else
        System.out.println(inp+" is not a leap year");

    }

}
