import java.util.Scanner;

public class EvenNOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check if it's even or odd");
        int num=sc.nextInt();

        if(num %2==0){
            System.out.println("The number "+num+ " is even.");
        }else {
            System.out.println("The number "+num+" is odd.");
        }
    }
}