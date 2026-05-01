//class R implements Runnable{
//    public void run(){
//        for(int i=0;i<5;i++){
//            System.out.println("HI");
//            try{
//                Thread.sleep(10);
//            } catch (InterruptedException e) { e.printStackTrace();}
//        }
//    }
//}
//class T implements Runnable{
//    public void run(){
//        for(int i=0;i<5;i++){
//            System.out.println("Hello");
//            try{
//                Thread.sleep(10);
//            } catch (InterruptedException e) { e.printStackTrace();}
//        }
//    }
//}
public class Runnabless {
    public static void main(String[] args) {
//        R obj1 = new R();
//        T obj2 = new T();
//        Thread t1 =new Thread(obj1);
//        Thread t2 =new Thread(obj2);
//        t1.start();
//        t2.start();

        Runnable obj1 = ()->
        {
                for(int i=0;i<5;i++){
                    System.out.println("HI");
                    try{
                        Thread.sleep(10);
                    } catch (InterruptedException e) { e.printStackTrace();}
                }
            };

        Runnable obj2 = ()->
        {
                for(int i=0;i<5;i++){
                    System.out.println("Hello");
                    try{
                        Thread.sleep(10);
                    } catch (InterruptedException e) { e.printStackTrace();}
                }
            };
        Thread t1 =new Thread(obj1);
        Thread t2 =new Thread(obj2);
        t1.start();
        t2.start();
    }

}
