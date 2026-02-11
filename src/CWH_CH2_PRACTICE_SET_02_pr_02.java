public class CWH_CH2_PRACTICE_SET_02_pr_02 {
     public static void main(String[]args) {
         char grade = 'C';
         // Encrypting the Grade
         grade = (char) (grade + 8);
         System.out.println(grade);

         // Decrypting the Grade
         grade = (char) (grade - 8);
         System.out.println(grade);
    }
}
