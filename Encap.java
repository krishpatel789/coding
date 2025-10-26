
class Acc 
{
    public String name="Hari";
    private int balance;
    
   
    public void setbalance(int bal)
    {
        balance+=bal;
    }
     public int getbalance()
    {
        return balance;
    }
  
}
public class Encap{
     public static void main(String args[])
    {
        Acc person1=new Acc();
        System.out.println(person1.getbalance());
        System.out.println(person1.name);
        person1.setbalance(500);
    
        System.out.println(person1.getbalance());

    }
}

