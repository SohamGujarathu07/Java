public class Enhance_For {
    public static void main(String[] args) {
        int marks [] ={87,88,78,54,85,77,75};
        System.out.println("The Marks are:" );
        for(int mrk : marks ){
            System.out.println(mrk);
        }
        
        int [] markss;
        markss = new int [5];
                // Initialization
                markss [0]=77;
                markss[1]=85;
                markss[3]=89;
                markss[4]=99;
                System.out.println("The marks are:");
                for(int mrk : markss ){
                    System.out.println(mrk);
                }            
    }
    
}