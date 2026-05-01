import java.util.Scanner;
public class Depreciation {
public static void main(String[] args) {
// The straight line method of computing the yearly depreciation of the value of an item is given by
// Depreciation = (Purchase price - Salvagevalue)/Years of service
// Write a Java program to determine the salvage value of an item when the purchase price,
// years of service and the annual depreciation is given.
Scanner sc = new Scanner(System.in);
System.out.println("Enter Purchase price");
long pp = sc.nextLong(); //pp = Purchase price;
System.out.println("Enter Depreciation Value");
long dep = sc.nextLong();//dep = Depreciation Value;
System.out.println("Enter Years of service");
long yos = sc.nextLong(); // yos = Years of service;
long sv; //sv = Salvage value;
sv = -(dep*yos-pp);
System.out.println(sv); 
}
    
}