package number_programs;

public class Factorial {
    public static int findFactorial(int number){
        if(number==0)return 1;
        int fact=1;
        for(int i=number;i>0;i--){
            fact*=i;
        }
        return fact;
    }
    public static int findFactorialRecursion(int number){
        if(number==0){
            return 1;
        }
        return number*findFactorialRecursion(number-1);
    }
    static void main(String[] args) {
        System.out.println(Factorial.findFactorial(5));
        System.out.println(findFactorialRecursion(5));
    }
}
