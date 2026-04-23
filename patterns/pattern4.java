public class pattern4 {
    public static void main(String[] args) {
        Pattern4(5);
    }
    static void Pattern4(int n){
        for(int row = 1; row<2*n; row++){
            int totalcolumns = row > n ? 2*n-1-row:row;
            for(int col = 1; col<=totalcolumns; col++){
                System.out.print( "* ");
            }
            System.out.println();
        }
    }
}
