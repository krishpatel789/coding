public class tryycatch {
    public static void main(String[] args) {
       try
       {
           int[] nums={1,2,3};
           System.out.println(nums[4]);
       }
       catch(ArrayIndexOutOfBoundsException e)
       {
           System.out.println("Error: Array Index Out Of Bounds");
       }
       finally
       {
           System.out.println("Execution reachec final block");
       }
    }
} 
    


