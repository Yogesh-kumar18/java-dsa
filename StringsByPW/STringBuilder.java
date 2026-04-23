import java.util.*;

public class STringBuilder {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("Hello ");
        str.append("world");
        System.out.println(str);

        str.setCharAt(0, 'm');
        System.out.println(str);
        str.insert(2, 'y');
        System.out.println(str);
        str.deleteCharAt(2);
        System.out.println(str);
        str.reverse();
        System.out.println(str);
        str.reverse();
        System.out.println(str);
        str.delete(2, 5);
        System.out.println(str);

        //how to take input in Strings?
        // Scanner sc = new Scanner(System.in); 
        // StringBuilder sb = new StringBuilder(sc.nextLine());
        //SYstem.out.println(sb);
    }
}
