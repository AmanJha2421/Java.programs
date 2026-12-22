import java.util.Scanner;

public class TryCatch {
    public static int yes(int a,int b){
        try {
            int c = a/b;
            return c;
        } catch (Exception e) {
            System.out.println(e);
        }
        finally{
            System.out.println("Program terminated");
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int a = 2000;
        // int b = 0;
        // try {
        //     int c = a/b;
        // } catch (Exception e) {
        //     System.out.println("Cannot divide the following numbers due to following reason : ");
        //     System.out.println(e);
        // }
        // try {
        //     System.out.println("Enter number");
        //     int a = sc.nextInt();
        //     System.out.println(a);
        //     try {
        //         int[] arr = {1,2,3,4,5};
        //         System.out.println("Enter index");
        //         int i = sc.nextInt();
        //         System.out.println(arr[i]);
        //     } catch (ArrayIndexOutOfBoundsException e) {
        //         System.out.println("Exception found, please enter corerct index");
        //     }
        // } catch (Exception e) {
        //     System.out.println("Exception found");
        // }
    //     int total_run = 0;
    //     int a = 200;
    //     int b = 10;
    //     while(true){
    //     try {
    //         System.out.println(a/b);
    //         b--;
    //     } catch (Exception e) {
    //         System.out.println(e);
    //         break;
    //     }
    //     finally{
    //         total_run++;
    //         System.out.println("Finally block");
    //         System.out.println("Total runs : "+total_run);
    //     }
    // }
        System.out.println(yes(50,0));
        
    }
}
