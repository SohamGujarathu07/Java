    import java.util.Scanner;
public class Matrix_Add {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter number of rows:");
            int rows = sc.nextInt();
            System.out.println("Enter number of columns:");
            int cloumn = sc.nextInt();

            int [][] firstMatrix = new int [rows][cloumn];
            int [][] secondMatrix = new int [rows][cloumn];
            int [][] sum = new int [rows][cloumn];

            System.out.println("Enter elements of 1st Matrix");
            for(int i =0;i<rows;i++){
                for(int j=0;j<cloumn;j++){
                    firstMatrix[i][j]=sc.nextInt();
                }
            }

            System.out.println("Enter elements of 2nd Matrix");
            for(int i =0;i<rows;i++){
                for(int j=0;j<cloumn;j++){
                    secondMatrix[i][j]=sc.nextInt();
                }
            }

            for(int i =0;i<rows;i++){
                for(int j=0;j<cloumn;j++){
                    sum[i][j] = firstMatrix[i][j]+secondMatrix[i][j];
                }
            }

            System.out.println("Result of addition of Matrix: ");
            for(int i =0;i<rows;i++){
                for(int j=0;j<cloumn;j++){
                    System.out.print(sum[i][j]+" ");
                }
                System.out.println();
            }
        }
    }
