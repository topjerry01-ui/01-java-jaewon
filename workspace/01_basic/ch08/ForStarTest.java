package ch08;

public class ForStarTest {
    public static void main(String[] args){
        star1();
        System.out.println();
        star2();
        System.out.println();
        star3();
        System.out.println();

    }

    // *****
    // *****
    // *****
    // *****
    // *****
    static void star1(){
        for(int i=0; i<5; i++){
            for(int k=0; k<5; k++){
                System.out.print("*");
            }
            System.out.println();
        }

    }

    // *
    // **
    // ***
    // ****
    // *****
    // .....
    // **50개**

    static void star2(){
        for(int i=0; i<1; i++){
            System.out.print("*");
        }
        System.out.println();

        for(int i=0; i<2; i++){
            System.out.print("*");
        }
        System.out.println();

        for(int i=0; i<3; i++){
            System.out.print("*");
        }
        System.out.println();

        for(int i=0; i<4; i++){
            System.out.print("*");
        }
        System.out.println();

        for(int i=0; i<5; i++){
            System.out.print("*");
        }
        System.out.println();
    }

    // *
    // **
    // ***
    // ****
    // *****
    // .....
    // **50개**

    static void star3() {
        for (int i = 0; i < 5; i++) { // i: 0, 1, 2, 3, 4
            for (int k = 0; k < 5; k++) { // 1, 2, 3, 4, 5
                System.out.print("*");
            }
            System.out.println();

        }


        // *****
        // ****
        // ***
        // **
        // *

    }}