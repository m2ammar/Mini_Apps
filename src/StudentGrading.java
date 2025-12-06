import java.util.Scanner;

public class StudentGrading {
    static double[] mathArr=new double[100];
    static double[] phyArr=new double[100];
    static double[] chemArr=new double[100];
    static double[] engArr=new double[100];
    static double[] urduArr=new double[100];
    static String[] nameArr=new String[100];
    static int[] standardArr=new int[100];
    static String[] gradeArr=new String[100];
    static int times=0;

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        while(true){
        System.out.println("You're Most Welcome to Student Grading System by Muhammad Ammar Saleem!");
        System.out.println("Add Students Marks");
        System.out.println("View Student Marks");
        System.out.println("View Class Average");
        System.out.println("Exit");

        String decision=sc.nextLine();

            if(decision.equalsIgnoreCase("Add Students Marks")){
                addStudentsMarks(sc);
            }else if(decision.equalsIgnoreCase("View Student Marks")){
                viewStudentMarks(sc);
            }else if(decision.equalsIgnoreCase("View Class Average")){
                viewClassAverage();
            }else if(decision.equalsIgnoreCase("Exit")){
                System.out.println("Thank you! for using Student Grading System");
                break;
            }else{
                System.out.println("Invalid Input!");
            }
        }
    }

    public static void addStudentsMarks(Scanner sc){

        while(true){
            System.out.println("Enter your name");
            String name=sc.nextLine();

            System.out.println("Enter your Class");
            int standard=sc.nextInt();

            System.out.println("Enter marks of Mathematics");
            double math=sc.nextDouble();

            System.out.println("Enter Marks of Physics");
            double phy=sc.nextDouble();

            System.out.println("Enter Marks of Chemistry");
            double chem=sc.nextDouble();

            System.out.println("Enter Marks of English");
            double eng=sc.nextDouble();

            System.out.println("Enter Marks of  Urdu");
            double urdu=sc.nextDouble();
            sc.nextLine();

            double total=math + phy + chem + eng + urdu;
            System.out.println("Your Marks are "+total+" out of 500");

            mathArr[times]=math;
            phyArr[times]=phy;
            chemArr[times]=chem;
            engArr[times]=eng;
            urduArr[times]=urdu;
            nameArr[times]=name;
            standardArr[times]=standard;
            times++;

            System.out.println("Want to Print Transcript Or Exit");
            String choice=sc.nextLine();

            if(choice.equalsIgnoreCase("Transcript")){
                Transcript(math, phy, chem, eng, urdu, total,name, standard );
            }else if(choice.equalsIgnoreCase("Exit")){
                break;
            }else {
                System.out.println("Invalid Input!");
            }
        }
    }
    public static void viewStudentMarks(Scanner sc){

        System.out.println("Enter Student name");
        String find=sc.nextLine();

        for(int i=0; i<nameArr.length; i++){
            if(nameArr[i].equalsIgnoreCase(find)){
                double total=mathArr[i]+phyArr[i]+chemArr[i]+engArr[i]+urduArr[i];

                System.out.println("=====================================================");
                System.out.println("Name: " + nameArr[i] + "\tClass: " + standardArr[i]);
                System.out.println("=====================================================");
                System.out.println("Math: " + mathArr[i]);
                System.out.println("Physics: " + phyArr[i]);
                System.out.println("Chemistry: " + chemArr[i]);
                System.out.println("English: " + engArr[i]);
                System.out.println("Urdu: " + urduArr[i]);
                System.out.println("Garde: "+gradeArr[i]+" |   Total Marks: " + total);
                System.out.println("=====================================================");
            }
        }
    }
    public static void viewClassAverage(){
        if(times==0){
            System.out.println("No data Available!");
            return;
        }
    double mathSum=0, phySum=0, chemSum=0, engSum=0, urduSum=0;

    for(int i=0; i<times; i++){
        mathSum += mathArr[i];
        phySum +=phyArr[i];
        chemSum +=chemArr[i];
        engSum +=engArr[i];
        urduSum +=urduArr[i];

        }
        System.out.println("==============================================");
        System.out.println("Mathematics Average: "+(mathSum/times));
        System.out.println("Physics Average: "+(phySum/times));
        System.out.println("Chemistry Average: "+(chemSum/times));
        System.out.println("English Average: "+(engSum/times));
        System.out.println("Urdu Average: "+(urduSum/times));
        System.out.println("==============================================");
    }

    public static void Transcript(double math, double phy, double chem, double eng, double urdu, double total,String name,int standard){

        String grade;
        if(total>=450 && total<=500){
           grade="A*";
        }else if(total>=400 && total<=449){
            grade="A";
        }else if(total>=350 && total<=399){
            grade="B";
        }else if(total>=300 && total<=349){
            grade="C";
        }else if(total>=250 && total<=299){
            grade="D";
        }else {
            grade = "Fail";
        }
        gradeArr[times-1]=grade;
        double per=(total/500.0)*100;

            System.out.println("=====================================================");
            System.out.println("Name: "+name.substring(0,1).toUpperCase()+name.substring(1).toLowerCase()+"\t     Class: "+standard);
            System.out.println("=====================================================");
            System.out.println("Subject      | Total | Obtain |");
            System.out.println("Mathematics  |  100  | "+math+"   |");
            System.out.println("Physics      |  100  | "+phy+"   |");
            System.out.println("Chemistry    |  100  | "+chem+"   |");
            System.out.println("English      |  100  | "+eng+"   |");
            System.out.println("Urdu         |  100  | "+urdu+"   |");
            System.out.println("======================================================");
            System.out.println("Grade: "+grade+" | Total Marks: "+total+" | Percentage: "+per);
            System.out.println("======================================================");
    }
}
