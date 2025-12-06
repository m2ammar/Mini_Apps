import java.util.Scanner;

public class LeapYear{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter year to check if the year is leap year or not");
        int year = sc.nextInt();

         if(year % 4==0){
             if(year % 100==0) {
                 if (year % 400 == 0) {
                     System.out.println("The " + year + " year is leap year.");
                 }else  {
                     System.out.println("The "+year+" year is not a leap year");
                 }
             }else System.out.println("The "+year+" year is leap year");
         }else {
             System.out.println("The "+year+" year is not leap year");
         }
    }

}