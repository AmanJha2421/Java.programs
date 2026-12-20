class Gm extends Thread{
    public void run(){
        int i=0;
        while(i<200){
            System.out.println("Good morning "+i);
            i++;
        }
    }
}
class wlc extends Thread{
    public void run(){
        // try {
        //     Thread.sleep(200);
        // } catch (Exception e) {
        //     e.printStackTrace();
        // }
        int i=0;
        while(i<200){
            System.out.println("Welcome "+i);
            i++;
        }
    }
}
public class Threds_PS {
    public static void main(String[] args){
        Gm gm1 = new Gm();
        wlc wc =new wlc();
        System.out.println(gm1.getPriority());
        System.out.println(wc.getPriority());
        gm1.setPriority(1);
        wc.setPriority(9);
        System.out.println(gm1.getPriority());
        System.out.println(wc.getPriority());
        // gm1.start();
        // wc.start();
        System.out.println(wc.getState());
        System.out.println(Thread.currentThread().getState());
    }
}
