public class OnetoN {
    public static void main(String[] args) {
       function(10, 1);
    }
    static void function(int n, int k){
        if(n<k){
            return;
        }
        System.out.println(k + " ");
        function(n,k+1);
    }
}
