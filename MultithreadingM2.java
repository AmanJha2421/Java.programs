class MyRunnable1 implements Runnable{
    public void run(){
        int i=0;
        while(i<500){
            System.out.println("Hello ji : "+i);
            i++;
        }
    }
}
class MyRunnable2 implements Runnable{
    public void run(){
        int i=0;
        while(i<500){
            System.out.println("Bolo jiii : "+i);
            i++;
        }
    }
}
public class MultithreadingM2 {
    public static void main(String[] args){
        MyRunnable1 Bullet1 = new MyRunnable1();
        Thread gun1 = new Thread(Bullet1);
        gun1.start();
        MyRunnable2 Bullet2 = new MyRunnable2();
        Thread gun2 = new Thread(Bullet2);
        gun2.start();
    }
}
