
import java.util.Scanner;

public class loops {
    public static void main(String[] args) {
        var sc=new Scanner(Sytem.in);
        System.out.println("Enter ");
        var noOfTerms=sc.nextInt();
        int currentTerm=0;
        while(currentTerm<=noOfTerms){
            System.out.println(fib1+" ");
            int temp=fib1 + fib2;
            fib1=fib2;
            fib2=temp;
            ++currentTerm
        }
    }
    
}
