import java.util.Scanner;
class InvalidIndex extends Exception{
    public String toString(){
        return "INVALID INDEX";
    }
    public String getMessage(){
        return "Invalid index message!!";
    }
}
public class ErrorsANDexceptionsPS {
    public static int index() throws InvalidIndex{
        Scanner sc = new Scanner(System.in);
        int[] arr = {23,56,23,78,2};
         int limit = 0;
         while(true){
            try {
                int z = sc.nextInt();
                return arr[z];
            } catch (Exception e) {
                ++limit;
                if(limit==5){
                    throw new InvalidIndex();
                }
                System.out.println("Enter valid index!!");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //  try {
        //     int a = 50;
        //     int b = sc.nextInt();
        //     int c = a/b;
        //     System.out.println(c);
        //  } catch (ArithmeticException e) {
        //     System.out.println("Haha");
        //  }
        //  catch(IllegalArgumentException e){
        //     System.out.println("Hehe");
        //  }
        try {
            System.out.println(index());
        } catch (Exception e) {
            System.out.println(e);
        } 
        
         
    }
}
