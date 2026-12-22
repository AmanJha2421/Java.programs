import java.util.Scanner;
class InvalidInputException extends Exception{
    public String toString(){
        return "Invalid Input!!!!";
    }
    public String getMessage(){
        return "Invalid Input Message!!!";
    }
}
class DvdByZeroException extends Exception{
    public String toString(){
        return "Cannot divide by zero!!!!";
    }
    public String getMessage(){
        return "Cannot divide by zero!!!";
    }
}
class LargeNumberException extends Exception{
    public String toString(){
        return "Input can't be greater than 100000 !!!!";
    }
    public String getMessage(){
        return "Input can't be greater than 100000 !!!";
    }
}
class MaxMultiplierReachedException extends Exception{
    public String toString(){
        return "Multiplier can't be greater than 7000 !!!!";
    }
    public String getMessage(){
        return "Input can't be greater than 7000 !!!";
    }
}
public class Exercise_6 {
    public static double calculator(double num1, char symb, double num2) throws InvalidInputException, MaxMultiplierReachedException , DvdByZeroException, LargeNumberException{
        if(num1>100000 || num2>100000){
            throw new LargeNumberException();
        }
        switch(symb){
            case '+' : return num1+num2;
            case '-' : return num1-num2;
            case '*' :{ 
                if(num1>7000 || num2>7000){
                throw new MaxMultiplierReachedException();
            }
                return num1*num2;
            }
            case '/' : {
                if(num2==0){
                throw new DvdByZeroException();
            }
                return num1/num2;

            }
            default : throw new InvalidInputException();
        }

    }
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("Welcome to the calculator\nEnter your 1st input");
        double a = sc.nextDouble();
        System.out.println("Enter operation to be done");
        char ch = sc.next().charAt(0);
        System.out.println("Enter your 2nd input");
        double b = sc.nextDouble();
        try{
        System.out.println("Result : "+calculator(a, ch, b));
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
