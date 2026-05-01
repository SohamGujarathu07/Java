public class Prime50 {

    public static void main(String[] args) {
        int count = 0;
        int number = 1;  

        while (count < 50) {
            if (isPrime(number) || number == 1) {  
                count++;
                System.out.println(count + "st Prime no = " + number);
            }
            number++;
        }
    }

    // Method to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false; 
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
