//DYSON FLYTON   NCE/SCI/075/23

import java.util.Scanner;
public class FlytonAverage{
    public static void main(String[]args){
        double a,b,c,d; //declaring variables

        Scanner input= new Scanner(System.in); //creating scanner object
        System.out.print("Enter first value: "); //prompt user to enter first value
        a=input.nextDouble(); // variable a accepting decimal numbers

        System.out.print("Enter second value: "); //prompt user to enter second value
        b=input.nextDouble();// variable b accepting float number

        System.out.print("Enter third value: "); //prompt the user to enter third number
        c=input.nextDouble(); // variable c accepting the float

        System.out.print("Enter fourth value: "); // prompt the user to enter last value
        d=input.nextDouble(); //variable d accepting the float

        double sum=a+b+c+d; // computer computing the sum

        double average=sum/4;//computer computing the sum

        System.out.println("Average of these numbers is: " +average); // outcome displayed
    }
}
