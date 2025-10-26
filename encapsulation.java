package OOPS;

public class encapsulation 
{
    String name="Hari";
    private int balance;
    
    public int getbalance()
    {
        return balance;
    }
    public void setbalance(int balance)
    {
        balance+=balance;
    }

    public static void main(String args[])
    {
        encapsulation person1=new encapsulation();
        System.out.println(person1.name);
    }
    
}
