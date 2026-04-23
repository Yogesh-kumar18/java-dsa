public class smallerletter {
    public static void main(String[] args) {
        
    }
    //main code is below which is on leetcode;
    static int smallestletterGTtarget(char[] letter, char target){
        int start = 0;
        int end = letter.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(target<letter[mid]){
                end = mid-1;
            }
            else if(target>letter[mid]){
                start = mid+1;
            }
        }
        return letter[start % letter.length];
        
    }
}
