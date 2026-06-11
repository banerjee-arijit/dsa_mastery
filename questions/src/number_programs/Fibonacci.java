package number_programs;

public class Fibonacci {
    public static void printFibonacciSeries(int number){
        int a=0;
        int b=1;
        System.out.print(a+" ");
        System.out.print(b+" ");
        for(int i=2;i<number;i++){
            int sum=a+b;
            System.out.print(sum+" ");
            a=b;
            b=sum;
        }
    }
    public static int printFibonacciSeriesUsingRecursion(int number){
        if(number==0){
            return 0;
        }
        if(number==1){
            return 1;
        }
        return printFibonacciSeriesUsingRecursion(number-1)+printFibonacciSeriesUsingRecursion(number-2);
    }
    static void main(String[] args) {
    Fibonacci.printFibonacciSeries(6);
    System.out.println(printFibonacciSeriesUsingRecursion(6));
    }
}