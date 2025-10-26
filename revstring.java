import java.util.*;
public class revstring 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String st="";
        int len=str.length();
        for(int i=len-1;i>=0;i--)
        {
            st=st+str.charAt(i);
        }

        if(str.equals(st))
        {
            System.out.println(str+" is a Palindrome");
        }
        else{System.out.println(str+" is not a Palindrome");}
    }
    
}
