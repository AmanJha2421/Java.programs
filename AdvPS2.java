import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;
class Mydep{
    @Deprecated
    public void dep(){
        System.out.println("Deprecated");
    }
}
interface ins{
    public void meth1();
}
public class AdvPS2 {
    @SuppressWarnings("deprecation") 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Mydep d = new Mydep();
        d.dep();
        // ins i = new ins() {
        //     @Override
        //     public void meth1(){
        //         System.out.println("Hello");
        //     }
        // };
        ins i = ()->{System.out.println("Hehe");};
        i.meth1();
        // File myFile = new File("Multiplication.txt");
        // try {
        //     myFile.createNewFile();
        // } catch (Exception e) {
        //     System.out.println("Exception");
        // }
        int n = sc.nextInt();
        try {
            FileWriter myfile = new FileWriter("Multiplication.txt");
            for(int j=1;j<=10;j++){
            myfile.write(n+"x"+j+"="+j*n+"\n");
        }
            myfile.close();
        } catch (Exception e) {
            System.out.println("Exception");
        }
       
    }
}
