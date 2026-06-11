package number_programs;

public class ArmStrong {
    public static String isArmStrongNumber(int number){
        int sum=0;
        int length=Integer.toString(number).length();
        int temp=number;
        while (number>0){
          int digit=number%10;
          sum+=(int)Math.pow(digit,length);
          number/=10;
        }
        return sum==temp?"number_programs.ArmStrong":"Not Armstrong";

    }
    static void main(String[] args) {
        System.out.println(ArmStrong.isArmStrongNumber(153));
    }
}
