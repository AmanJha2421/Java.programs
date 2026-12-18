class MyThread extends Thread{
    public void run(){
        while(true){
        System.out.println("hello");
        }
    }
}
class MyThread2 extends Thread{
    public void run(){
        while(true){
        System.out.println("Namaste");
        }
    }
}
public class multithreadingM1 {
    public static void main(String[] args){
        // System.out.println("Hello");
        MyThread m1 = new MyThread();
        MyThread2 m2 = new MyThread2();
        // m1.start();
        // m2.start();
        System.out.println(m1.activeCount());
    }
}
