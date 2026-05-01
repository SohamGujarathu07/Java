

public class useOfMethods {
    public static int multiply(int a, int b){ 

        int product = a*b;
        return product;
    }
    public static int factoria(int n){
        int f = 1;
        for(int i=1;i<=n;i++){
            f = i * f;
        }
         return f;
    }
    public static int Bino_Coeff(int n,int r){
        int n_fact = factoria(n);
        int r_fact = factoria(r);
        int nmr_fact = factoria(n-r);
        int value_nCr = n_fact/(r_fact*nmr_fact);
        return value_nCr;
    }
    public static void main(String[] args) {
        // multiply 
        int prod = multiply(7,10);
        System.out.println("The product is:"+ prod);

        // Factorial
        int fact = factoria(4);
        System.out.println("Factorial value is:" + fact);

        // Binomial function
        int B = Bino_Coeff(5,2);
        System.out.println("The value of Binomial Coefficient is:" + B);
    }
}
