import java.util.Scanner;
public class practice_problemas {
    public static void main(String[] args){
//        problem 1
        float [] marks = {77.5f,97.5f,88.0f,75.5f,86.0f};
        float sum =0;
        for (float elements: marks){
        sum = sum + elements;
        }
        System.out.println("the value of sum is :" + sum);

//        problem 2
        int [] num = {55,45,56,77,75,87,88,86,98,97,99,};
        System.out.print("Enter the number:");
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
//        int num1 = 77;
        boolean isInArray = false;
        for(int elements:num){
            if (num1==elements){
                isInArray= true;
                break;
           }
        }
        if(isInArray){
            System.out.println("The number is present  in array");
        }
        else{
            System.out.println("The number is not present in array");
        }

//        problem 3
        float [] marks1 = {77.5f,97.5f,88.0f,75.5f,86.0f};
        float sum1 =0;
        for (float elements: marks1){
            sum1 = sum1 + elements;
        }
        System.out.println("the value of sum is :" + sum1/ marks1.length);

//        problem4
        int [][] mat1 ={{1,2,3},
                        {4,5,6}};
        int [][] mat2 ={{9,8,7},
                        {6,5,4}};
        int [][] result ={{0,0,0},
                          {0,0,0}};
//        Printing 2D Array
        for (int i=0;i<mat1.length;i++){
            for (int j=0; j<mat1[i].length;j++){
                result [i][j] = mat1 [i][j] + mat2 [i][j];
                System.out.print(result [i][j] +" ");
//                System.out.printf("Setting values for i=%d and j=%d",i,j);
            }
            System.out.println("");
        }

//        problem 5
        int [] a = {1,2,3,4,5,6};
        int l = a.length;
        int n = Math.floorDiv(l,2);
        int temp;  //temp = temporary space to store the element
        for (int i=0;i<n;i++){
            temp = a[i];
            a[i]=a[l-i-1];
            a[l-i-1]=temp;
        }
        System.out.println("The reverse Array is:");
        for (int element:a){
            System.out.print(element +" ");
        }
        System.out.println("");

//        problem 6
        int [] arr ={55,45,56,77,75,87,88,86,98,97,99,-2100,3000};
        int max = Integer.MIN_VALUE;
        for (int e: arr){
            if (e>max){
                max = e;
            }
        }
        System.out.println("Maximum number in array is :" + max);

//        problem 7
        int [] ar ={55,45,56,77,75,87,88,86,2100,97,-2100,-3000};
        int min = Integer.MAX_VALUE;
        for (int e: ar){
            if (e<min){
                min = e;
            }
        }
        System.out.println("Minimum number in array is :" + min);

//        problem 8
        boolean isSorted = true;
        int [] arrr = {1,2,3876,4444,5,6};
        for(int i=0;i<arrr.length-1;i++){
            if(arrr[i]>arrr[i+1]){
                isSorted = false;
                break;
            }
        }
        if(isSorted){
            System.out.println("sorted");
        }
        else{
            System.out.println("Not sorted");
        }


    }
}
