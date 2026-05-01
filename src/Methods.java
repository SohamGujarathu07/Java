public class Methods {
    static void str(){
        System.out.println("Ganpati Bappa Moriya!!!!!");
    }
    static void strrr (int a) {
        System.out.println("Bappa Commin Soon just" + a +" days left");
    }
    static int logic(int x,int y) {
        int z;
        if (x > y) {
            z = (x + y);
        } else {
            z = (x + y) * 100;
        }
        return z;
    }
    static void change(int [] arr){
        arr[0] = 77;
    }
    //   !!!!!!!!!!!!!!!!!!! VARIABLE ARGUMENTS (VarArgs)!!!!!!!!!!!!!!!!!
    static int sum(int ... arr){
        int result =0;
        for (int a:arr){
            result += a;
        }
        return result;
    }

    //!!!!!!!!!!! Main functin!!!!!!!!!!!!!
    public static void main(String[] args){
        str();

        strrr(7);

        int a=75;
       int b=25;
        int c;
        c = logic(a,b);
        System.out.println(c);

        int a1=25;
        int b1=75;
        int c1;
        c1 = logic(a1,b1);
        System.out.println(c1);


    int [] marks ={54,56,78,75,98,94};
    change(marks);
        System.out.println("value at marks[0] is :" + marks[0]);


//   !!!!!!!!!!!!!!!!!!! VARIABLE ARGUMENTS (VarArgs)!!!!!!!!!!!!!!!!!
       System.out.println(sum());
       System.out.println("The sum is " + sum(1,2));
       System.out.println("The sum is " + sum(1,2,3));
       System.out.println("The sum is " + sum(1,2,3,4));
       System.out.println("The sum is " + sum(1,2,3,4,5,6));
   }
}
