// Functional interface annotation
@FunctionalInterface
interface hello{
    public void hell();
    // public void hill();
}
class ano extends testing{
    // Override annotations
    @Override
    public void setA(int a){
        System.out.println("A setted as : "+a);
    }
    // Deprecated annotation?\
    @Deprecated
    public static  int sum(int a,int b){
        return a+b;
    }
}

public class JavaAnnotations {
    // Supresses warnings given by compiler
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        ano a = new ano();
        ano.sum(1,2);
    }
}
