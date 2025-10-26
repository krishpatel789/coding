//throws

class throwss
{
    public static void main(String[] args)
    {
        try
        {
            divison(10,0);
        }
        catch(ArithmeticException e)
        {
            System.out.println("Error: Cannot divide by  zero");
        }
        
    }
    public static  void  divison(int a,int b) 
    {
    
            int result=a/b;
            System.out.println(result);
       
    }
}