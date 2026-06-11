package number_programs;

public class DuckNumber {
    public static String duckNumber(int n){
        int temp=n;
        while (temp>=10){
            if(temp%10==0){
                return "Duck Number";
            }
            temp/=10;
        }
        return "Not Duck Number";
    }
    static void main(String[] args) {
        System.out.println(DuckNumber.duckNumber(1023));
    }
}
