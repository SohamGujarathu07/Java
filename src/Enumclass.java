enum Laptopp{
    Asus(60000),Dell(50000),Mackbook(90000),Acre(70000);
    private int price;
// constructor
    Laptopp(int price) {
        this.price = price;
    }
//   getters and setters
    public int getprice(){
        return price;
    }
    public void setprice(int price){
        this.price= price;
    }
}

public class Enumclass {
    public static void main(String[] args) {
        Laptopp lap = Laptopp.Asus;
        System.out.println(lap +":" + lap.getprice());
    }
}
