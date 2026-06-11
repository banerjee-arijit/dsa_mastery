package number_programs;

public class FactorOfNumber {
    public  static void printAllFactor(int n){
        for(int i=1;i<=n;i++){
            if(n%i==0){
                System.out.println(i);
            }
        }
    }
    static void main(String[] args) {
        FactorOfNumber.printAllFactor(12);
    }
}
