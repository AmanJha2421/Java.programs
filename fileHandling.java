import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class fileHandling {
    public static void main(String[] args) {

        // CREATING A JAVA FILE

        File file = new File("Hello.txt");
        try {
            file.createNewFile();
        } catch (Exception e) {
            System.out.println("Couldn't create file");
            e.printStackTrace();
        }

        // WRITTING IN A JAVA FILE

        try {
            FileWriter MyFile = new FileWriter("Hello.txt", true);
        MyFile.write("\nAppended text");
        MyFile.close();
        } catch (Exception e) {
            System.out.println("Couldn't create file");
        }

        // READING FROM A JAVA FILE

        File myFile = new File("Hello.txt");
        try {
            Scanner sc = new Scanner(myFile);
            while(sc.hasNextLine()){
            System.out.println(sc.nextLine());
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Couldn't create file");
        }

        // DELETING A FILE

        File Myfile = new File("hello.class");
        Myfile.delete();
        
    }
}
