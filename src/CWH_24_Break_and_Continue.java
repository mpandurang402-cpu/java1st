public class CWH_24_Break_and_Continue {
    public static void main(String[] args) {
        // Break and Continue Using Loops
        // By Using For Loop
//        for (int i=10; i<=90; i++){
//            System.out.println(i);
//            System.out.println("java is Awesome!");
//            if (i==45){
//                System.out.println("Ending the loop!");
//                break;
//            }
//        }

        // By Using While Loop
//        int i = 10;
//        while(i<50){
//            System.out.println(i);
//            System.out.println("java is Awesome!");
//            if(i==35){
//                System.out.println("Ending the Loop!");
//                break;
//
//            }
//            i++;
//        }
//        System.out.println("loop ends here");

        // By Using Do While Loop
//        int i = 10;
//        do{
//            System.out.println(i);
//            System.out.println("java is Awesome!");
//            if(i==36) {
//                System.out.println("Ending the loop");
//                break;
//            }
//            i++;
//            }while(i<50);
//                System.out.println("Loop Ends Here");
//
//
//
//        }

        // By Using Continue Statement using For Loop
//        for (int i = 0; i<40; i++) {
//            if (i==2) {
//                System.out.println("java is Awesome");
//                continue;
//            }
//            System.out.println(i);
//            System.out.println("loop is Ending");
//        }
        // By Using Do While Loop

        int i = 0;
        do{
            i++;
            if(i==2) {
                System.out.println("Ending the loop");
                continue;
            }
            System.out.println(i);
            System.out.println("java is Awesome!");
            }while(i<5);
                System.out.println("Loop Ends Here");

    }
}

