import java.util.Scanner;
public class CWH_18_if_else {
   public static void main(String[] args) {
       int age;
       System.out.println("Please Enter Your Age");
       Scanner sc = new Scanner(System.in);
       age = sc.nextInt();
       if (age>=55) {
           System.out.println("You Are Experienced");
       }
       else if (age>=45) {
           System.out.println("You Are Semi Experienced");
       }
       else if (age>=35) {
           System.out.println("You Are Semi Semi Experienced");
       }
       else  {
           System.out.println("You are not capable for this activity");
       }
    }
}
