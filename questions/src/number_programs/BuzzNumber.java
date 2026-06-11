package number_programs;

public class BuzzNumber {
    public static String isBuzzNumber(int n){
        if(n%7==0 || n%10==7)return "Buzz Number";
        return "Not Buzz Number";
    }
    static void main(String[] args) {
        System.out.println(BuzzNumber.isBuzzNumber(17));
    }
}
