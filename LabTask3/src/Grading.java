import java.util.Scanner;

public class Grading {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your total marks");
        int marks=sc.nextInt();

        if(marks>=90 && marks<=100){
            System.out.println("Exceptional! you have achieved A grade");
        }else if(marks>=80 && marks<=89){
            System.out.println("Excellent! you have achieved B grade");
        }else if(marks>=70 && marks<=79){
            System.out.println("Congratulation! you have achieved C grade");
        }else if(marks>=60 && marks<=69){
            System.out.println("You have achieved D grade");
        }else {
            System.out.println("You have achieved F garde");
        }
    }
}
