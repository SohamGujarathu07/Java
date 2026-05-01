
class P extends Thread{
    public void run(){
        for(int i=0;i<50;i++){
            System.out.println("HI");
            try{
                Thread.sleep(10);
            } catch (InterruptedException e) { e.printStackTrace();}
        }
    }
}
class Q extends Thread{
    public void run(){
        for(int i=0;i<50;i++){
            System.out.println("Hello");
            try{
                Thread.sleep(10);
            } catch (InterruptedException e) { e.printStackTrace();}
        }
    }
}
public class Threadsss {
    public static void main(String[] args) {
        P obj1 = new P();
        Q obj2 = new Q();
        obj1.start();
        try{
            Thread.sleep(5);
        } catch (InterruptedException e) { e.printStackTrace();}
        obj2.start();
    }
}
