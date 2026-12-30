package ch08;

public class ForSolve {
    public static void main(String[] args){
        int sum = 0;

        // 1~100 합계
        for(int i = 1; i <=100; i++){
            sum += i;
        }

        System.out.println("1부터 100까지의 합계: " + sum);


        // 1~100 홀수 합계
        int sum1 = 0;
        for(int i = 1; i <=100; i++){
            if(i % 2 != 0){
                sum1 += i;
            }
        }
        System.out.println("1부터 100까지의 홀수 합: " +sum1);

        // 1~100 짝수 합계
        int sum2 = 0;
        for(int i = 2; i <=100; i+=2){
            sum2 += i;
        }

        System.out.println("1부터 100까지의 짝수 합: " +sum2);



    }
}
