import java.util.*;
public class RemovedA{
    public static void main(String[] args) {
       // System.out.println(removedA("baccadh"));
        System.out.println(removeappNotApple("bcappdeappledf"));
    }
    static void removed(String proc, String unproc){
        if(unproc.isEmpty()){
            System.out.println(proc);
            return;
        }
        char ch = unproc.charAt(0);
        if(ch == 'a'){
            removed(proc, unproc.substring(1));
        }
        else{
            removed(proc+ch, unproc.substring(1));
        }
    }

    static String removedA(String unproc){
        if(unproc.isEmpty()){
            return "";
        }
        char ch = unproc.charAt(0);
        if(ch == 'a'){
           return removedA(unproc.substring(1));
        }
        else{
           return ch + removedA(unproc.substring(1));
        }
    }

    static String removeapple(String unproc){
        if(unproc.isEmpty()){
            return "";
        }

        if(unproc.startsWith("apple")){
           return removeapple(unproc.substring(5));
        }
        else{
           return unproc.charAt(0) + removeapple(unproc.substring(1));
        }
    }

    static String removeappNotApple(String unproc){
        if(unproc.isEmpty()){
            return "";
        }

        if(unproc.startsWith("app") && !unproc.startsWith("apple")){
           return removeappNotApple(unproc.substring(3));
        }
        else{
           return unproc.charAt(0) + removeappNotApple(unproc.substring(1));
        }
    }
}