import java.util.Scanner;
class Myexception extends Exception{
    @Override
    public String toString(){
        return " Exception occurred";
    }
    @Override
    public String getMessage() {
        return " Exception message";
    }
}
public class exceptionClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a>5){
            try{
                throw new Myexception();
                // throw new ArithmeticException("Exception");
            }
            catch(Exception e){
                // System.out.println(e); //returns toString() 
                System.out.println(e.getMessage());
                System.out.println(e.toString());
                e.printStackTrace();

            }
            System.out.println("hrhef");
        }
    }
}
