public class TryCatch {
    public static void main(String[] args) {
        int a = 2000;
        int b = 0;
        try {
            int c = a/b;
        } catch (Exception e) {
            System.out.println("Cannot divide the following numbers due to following reason : ");
            System.out.println(e);
        }
    }
}
