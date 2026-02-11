import java.util.Scanner;
public class CWH_19_Switch_Case {
    public static void main(String[] args) {
        String var =  "Sumit";

        switch (var) {
            case "Pandurang" -> System.out.println("you are become an Adult!");
            case "Sumit" -> System.out.println("you are become an pilot!");
            case "Shubham" -> System.out.println("you are become an officer!");
            default -> System.out.println("enjoy your life");
        }
        System.out.println("thank you for using my java code");
    }
}
