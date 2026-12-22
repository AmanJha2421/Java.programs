import java.util.Scanner;
class NegativeException extends Exception{
    @Override
    public String toString(){
        return "Side can't be negative";
    }
    @Override
    public String getMessage() {
        return "Side can't be negative";
    }
}
class square{
    double Area;
    public double area(int side) throws NegativeException{
        if(side<0){
            throw new NegativeException();
        }
        Area = side*side;
        return Area;
    }
}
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
        // int a = sc.nextInt();
        // if(a>5){
        //     try{
        //         throw new Myexception();
        //         // throw new ArithmeticException("Exception");
        //     }
        //     catch(Exception e){
        //         // System.out.println(e); //returns toString() 
        //         System.out.println(e.getMessage());
        //         System.out.println(e.toString());
        //         e.printStackTrace();

        //     }
        //     System.out.println("hrhef");
        // }
        square sq = new square();
        try {
            double result = sq.area(-4);
            System.out.println(result);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
