import java.time.LocalDate;
import java.util.*;
public class LiberaryManagementSystem {
    public static void Intro(){
        // Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the Serial Number of operation you want to choose : ");
        System.out.println("1. View book info\n2. Issue Books\n3. Return issued books\n4. Add Books\n5. Exit\n6. Customer info(Staff only) ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LocalDate Date = LocalDate.now();
        LinkedList<String> books = new LinkedList<>();
        LinkedList<String> Names = new LinkedList<>();
        LinkedList<LocalDate> Dates = new LinkedList<>();        
        LinkedList<String> IssuedBooks = new LinkedList<>();


        books.add("The Alchemist By Paulo Coelho");
        books.add("Atomic Habits By James Clear");
        books.add("Rich Dad Poor Dad By Robert Kiyosaki");
        books.add("The Psychology of Money By Morgan Housel");
        books.add("1984 By George Orwell");
        books.add("The Great Gatsby By F. Scott Fitzgerald");
        books.add("Harry Potter and the Philosopher's Stone By J.K. Rowling");
        books.add("To Kill a Mockingbird By Harper Lee");
        books.add("The Diary of a Young Girl By Anne Frank");
        books.add("Ikigai By Héctor García and Francesc Miralles");
        System.out.println("Welcome to the Central library :)");  
        Intro();
         
        
        for(int k=1;k>0;k++){ 
        int n = sc.nextInt();
        sc.nextLine();
        if(n==5){
            System.out.println("Thanks for visiting :)");
            break;
        }
        else if(n==1){
            System.out.println("Below are the available books in the library: \n.\n.");
                for(int i=0;i<books.size();i++){
                    System.out.println(i+1+". "+books.get(i));
                }
                Intro();
        }
        else if(n==2){
            System.out.println("Enter your name");
            Names.addLast(sc.nextLine());
            System.out.println("Enter Serial number of book to be issued(Can be viewed on {View book info})");
            try {
            int issue = sc.nextInt();
            System.out.println("Issuing details");
            System.out.println("Issued Book : "+books.get(issue-1));
            IssuedBooks.addLast(books.get(issue-1));
            System.out.println("Issued by : "+Names.getLast());
            System.out.println("Issued on : "+Date);
            Dates.addLast(Date);
            books.remove(issue-1);
            } catch (Exception e) {
                System.out.println("Book at given Serial number is not Available!!");
            }
            Intro();
        }
        else if(n==4){
            System.out.println("Enter name of book you want to add with author name : ");
            books.addLast(sc.nextLine());
            System.out.println("Book has been added");
            Intro();
        }
        else if(n==3){
            System.out.println("The following books have been issued by you\nEnter Serial number of book to return from below : ");
            for(int j=0;j<IssuedBooks.size();j++){
                System.out.println(j+1+". "+IssuedBooks.get(j));
            }
            if(IssuedBooks.isEmpty()){
                System.out.println("You have not issued any book");
                Intro();
                continue;
            }
            int rtrn = sc.nextInt();
            books.addLast(IssuedBooks.get(rtrn-1));
            IssuedBooks.remove(rtrn-1);
            Names.remove(rtrn-1);
            Dates.remove(rtrn-1);
            System.out.println("Thanks for returing the book");
            Intro();
        }
        else if(n==6){
            System.out.println("Enter operation to perform\n.\n.\n1. Books in stock\n2.Issued books details");
            int z =sc.nextInt();
            if(z==1){
                System.out.println(books);
            }
            else if(z==2){
                if(IssuedBooks.isEmpty()){
                    System.out.println("No book is issued yet");
                }
                else{
                System.out.println("Books issued : "+IssuedBooks);
                System.out.println("Issued by : "+Names);
                System.out.println("On date : "+Dates);
                }
            }
            else{
                System.out.println("Enter valid input");
            }
            Intro();
        }
        else{
            System.out.println("Enter valid operation");
            Intro();
        }
    }
    }
}

