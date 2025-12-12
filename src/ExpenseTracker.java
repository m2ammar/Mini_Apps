import java.util.Scanner;

public class ExpenseTracker {
    static double[] groceries = new double[100];// started from static so we can use these variable
    static double[] laundry = new double[100];//in method within a class without passing parameter in the method by just simply calling them
    static double[] electricity = new double[100];
    static  double[] miscellaneous = new double[100];
    static int count = 0;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Personal Expense Tracker!");

        while(true) {
            System.out.println("Add Expense");
            System.out.println("View Expense by Category");
            System.out.println("View Overall Expense");
            System.out.println("Exit");
            String choice = sc.nextLine();

            if(choice.equalsIgnoreCase("Add Expense"))
            {
                AddExpense(sc);
            }else if(choice.equalsIgnoreCase("View Expense by Category")){
                ViewExpenseByCategory(groceries,laundry, electricity,miscellaneous,count, sc);
            }else if(choice.equalsIgnoreCase("View Overall Expense")){
                viewOverallExpense();
            }else if(choice.equalsIgnoreCase("Exit")){
                System.out.println("Thank you for using Personal Expense Tracker!");
                break;
            }else{
                System.out.println("Invalid choice. Try again!");
            }
        }
    }
    public static void AddExpense(Scanner sc){
        while(true) {
            System.out.println("Enter Groceries Total");
            double totalGro = sc.nextDouble();

            System.out.println("Enter Laundry's Total");
            double totalLaundry = sc.nextDouble();

            System.out.println("Electricity Bill");
            double totalElect = sc.nextDouble();

            System.out.println("Enter Miscellaneous");
            double misc = sc.nextDouble();
            sc.nextLine();

            double grandTotal = totalGro + totalElect + totalLaundry + misc;
            System.out.println("Your Grand Total is " + grandTotal);

            groceries[count] = totalGro;
            laundry[count] = totalLaundry;
            electricity[count] = totalElect;
            miscellaneous[count] =misc;
            count++;
            System.out.println("Want to Add more Expense or Exit");
            String choice=sc.nextLine();

            if(choice.equalsIgnoreCase("Add more")){
                continue;
            }else if(choice.equalsIgnoreCase("Exit")){
                break;
            }else{
                System.out.println("Invalid! Input");
                continue;
            }
        }

    }

    public static void ViewExpenseByCategory(double[] groceries,double[] laundry, double[] electricity,double[] miscellaneous, int count,Scanner sc) {
        // we can neglect the parameter since these are static method or variable
        System.out.println("Enter Category: Groceries, Laundry, Electricity, Miscellaneous");
        String cat = sc.nextLine();
        if (!(cat.equalsIgnoreCase("Groceries") ||
                cat.equalsIgnoreCase("Laundry") ||
                cat.equalsIgnoreCase("Electricity") ||
                cat.equalsIgnoreCase("Miscellaneous"))){
            System.out.println("Invalid category!");
        return; // exit method early
    }

        for(int i=0; i<count; i++) {
            if (cat.equalsIgnoreCase("Groceries")) {
                System.out.println(groceries[i]);
            }else if(cat.equalsIgnoreCase("Laundry")){
                System.out.println(laundry[i]);
            }else if(cat.equalsIgnoreCase("Electricity")){
                System.out.println(electricity[i]);
            }else if(cat.equalsIgnoreCase("Miscellaneous")){
                System.out.println(miscellaneous[i]);
            }
        }
    }

    public static void viewOverallExpense(){
        double total = 0;
        for(int i = 0; i < count; i++) {
            total += groceries[i] + laundry[i] + electricity[i] + miscellaneous[i];
        }
        System.out.println("Total expenses overall: " + total);
    }
}