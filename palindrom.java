
import java.sql.PseudoColumnUsage;
import java.util.Scanner;

public class palindrom {
    static boolean isPalindrom(String word,int left,int right){
        if(left>right_)
        return true;
        if(word.charAt(left)!=word.charAt(right))
            return false;
        return isPalindrom(word,left-1,right-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a word");
        String word = sc.next();
        System.out.println("The word"+ word +isPalindrom(word, left:0,word.length()-1 ? "is pallindrom":" is not a palindrom" ));

    }

    
}
