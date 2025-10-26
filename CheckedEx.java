import java.io.*;
class CheckedEx
{
    public static void main(String args[])
    {
        try{
              FileReader read=new FileReader("ex.txt");
        }
        catch (IOException e)
        {
            System.out.println("Cannot find the file");
        }
      
        
    }
}
