import java.util.Scanner;
public class CWH_CH4_pr01 {
    public static void main(String[] args) {

//        Question 1
//        int a = 10;
//        if(a=15) {
//            System.out.println("I am 15");
//        }
//        else{
//            System.out.println("I am not 15");
//        }

//        Question 2
//        byte  m1,m2,m3;
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the marks of Physics");
//         m1 = sc.nextByte();
//
//        System.out.println("Enter the marks of Chemistry");
//        m2 = sc.nextByte();
//
//        System.out.println("Enter the marks of Biology");
//        m3 = sc.nextByte();
//
//        float avg = (m1+m2+m3)/3.0f;
//        System.out.println("your overall percentage is:"+avg);
//        if (avg>=40 && m1>=33 && m2>=33 && m3>=33){
//            System.out.println("Congratulations, You have been promoted!!!");
//        }
//        else{
//            System.out.println("Sorry, you have not been promoted. please try again");
//        }

//        Question 3
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter your income pays in anum:");
//        float tax = 0;
//        float income = sc.nextFloat();
//        if (income < 2.5) {
//            tax = tax + 0;
//        }
//        else if (income > 2.5f && income < 5.0f) {
//            tax = tax + 0.05f * (income - 2.5f);
//        }
//        else if (income > 5.0f && income < 10.0f) {
//            tax = tax + 0.05f * (5.0f - 2.5f);
//            tax = tax + 0.2f * (income - 2.5f);
//        }
//        else if (income > 10.0f) {
//            tax = tax + 0.05f * (5.0f - 2.5f);
//            tax = tax + 0.2f * (10.0f - 5.0f);
//            tax = tax + 0.3f * (income - 10.0f);
//        }
//        System.out.println("The total tax paid by the Employee is " + tax);

//        Question no. 4
        Scanner sc = new Scanner(System.in);
        int day = sc.nextInt();
        switch (day){
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");

        }


    }
}

