package number_programs;

public class SumOfFirstNNaturalNumber {
    public  static  int sumOfFirstNNaturalNumber(int n){
        int sum=0;
        for(int i=1;i<=n;i++){
            sum+=i;
        }
        return sum;
    }
    static void main(String[] args) {
        System.out.println(SumOfFirstNNaturalNumber.sumOfFirstNNaturalNumber(5));
    }
}
