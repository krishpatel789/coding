public class Customerror {
   public static void main(String args[]) 
   {
    ageLimit(15);
   }

   public static void ageLimit(int age)
   {
    if(age<18)
    {
        throw new ArithmeticException("Access Denied: Age must be 18 and older");
        
    }
    else
    {
        System.out.println("Access Granted");
    }

   }

}









