import java.util.Scanner;
public class ExceptionHandling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] index = new int[3];
        index[0] = 10;
        index[1] = 100;
        index[2] = 1000;
        
        try {
            System.out.println("Enter the index of divident : ");
            int dvd = sc.nextInt();
            System.out.println("Enter Divisor : ");
            int div = sc.nextInt();
            System.out.println("Divisor : "+index[div]);
            System.out.println("Result : "+(index[dvd]/div));
        } catch (ArithmeticException e) {
            System.out.println("ArithimeticException Occurred!!!");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException Occurred!!!");
        } catch (Exception e) {
            System.out.println("Some other Exception Occurred!!!");
        }
    }
}
