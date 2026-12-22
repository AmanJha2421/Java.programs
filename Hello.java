import java.util.Scanner;
class hello 
{
    public static void main(String []args)
{
    Scanner sc = new Scanner(System.in);
    // Arithimetic Exception

    // int num1 = 5;
    // int num2 = 0;
    // int result = num1/num2;
    // System.out.print(result);

    // ArrayIndexOutOfBound Exception

    // int[] arr = new int[5];
    // System.out.println(arr[50]);

    // Illegal Exception

    // Thread t = new Thread();
    // t.setPriority(15);
    int[] arr = new int[5];
    for(int i=0;i<5;i++){
        arr[i] = sc.nextInt();
    }
    for(int e : arr){
        System.out.println(e);
    } 
}
}
