import java.util.Scanner;
public class COW_06_First_exercise {
    public static void main(String[] args) {
        System.out.println(" Enter the marks of Students");
        Scanner A1 = new Scanner(System.in);

        System.out.println(" Enter the marks of Marathi");
        int Marathi = A1.nextInt();

        System.out.println(" Enter the marks of Hindi");
        int Hindi = A1.nextInt();

        System.out.println("Enter the marks of English");
        int English = A1.nextInt();

        System.out.println(" Enter the marks of Physics");
        int Physics = A1.nextInt();

        int TotalMarks = Marathi+ Hindi+ English+ Physics;
        float Percentage = ( TotalMarks / 500.0f)*100;

        System.out.println("Total Marks = " + TotalMarks + " out of 500");
        System.out.println("Percentage = " + Percentage + "%");
    }


}
