import java.util.*;

public class Casecheck {
    public static void main(String[] args) {
      //Q : we enter a alphabet or character and it will tell letter is upper case or lower case;
      Scanner in = new Scanner(System.in);  
      char ch = in.next().trim().charAt(0);
      //charAt ...means give me the character at index 0 of string;
      //and in.next().trim()is a string, trim basically remove the extra space like if we write __r then trim basically remove the space;
      /*
       charAt is function which gives the character of array of given index;
       like  we have a string array 
       string word = "hello";
       System.out.pritnln(word.charAt(0));
       */
        if(ch>='a' && ch<='z'){
            System.out.println("character type is lower case");
        }
        else if(ch>='A' && ch<='Z'){
            System.out.println("character type is uper case");
        }
        else{
            System.out.println("mix character");
        }
    }
}
