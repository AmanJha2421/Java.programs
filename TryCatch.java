import java.util.Scanner;
public class TryCatch {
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
        try {
            System.out.println("Enter number");
            int a = sc.nextInt();
            System.out.println(a);
            try {
                int[] arr = {1,2,3,4,5};
                System.out.println("Enter index");
                int i = sc.nextInt();
                System.out.println(arr[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Exception found, please enter corerct index");
            }
        } catch (Exception e) {
            System.out.println("Exception found");
        }
        
    }
}
