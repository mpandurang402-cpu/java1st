import java.util.Scanner;
public class CWH_22_Do_while {
    public static void main(String[] args) {

//        int a = 10;
//        do {
//            System.out.println(a);
//            a++;
//        } while(a<6);

        int i = 1;
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter value of n ");
        int n  = sc.nextInt();

        do {
            System.out.println(i + "");
            i++;
        }while(i<=n);
        }

    }

