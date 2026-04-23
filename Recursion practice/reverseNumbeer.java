public class reverseNumbeer {
    public static void main(String[] args) {
        reverse(12345);
        System.out.print(sum);
       palindrome(12345, sum);
    }
    static  int sum = 0;//global variable declaration
    static void reverse(int n){
        if(n == 0){
            return;
        }
        int rem = n%10;
        sum = sum*10 + rem;
        reverse(n/10);
    }
    static boolean palindrome(int n,int sum){
        if(sum == n){
            return true;
        }
        return false;
    }
}
