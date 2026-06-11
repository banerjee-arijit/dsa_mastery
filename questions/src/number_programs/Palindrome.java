package number_programs;

public class Palindrome {
    public static boolean isPalindrome(int number){
        int temp=number;
        int reverse=0;
        while (number>0){
            int digit=number%10;
            reverse=reverse*10+digit;
            number/=10;
        }
        return reverse==temp;
    }
    static void main(String[] args) {
        System.out.println(Palindrome.isPalindrome(121));
    }
}
