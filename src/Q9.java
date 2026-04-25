
import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str=input.nextLine();

        char firstCharecter,lastCharecter;
        firstCharecter=str.charAt(0);
        lastCharecter=str.charAt(str.length()-1);
        int legthOfString=str.length();

        System.out.println(legthOfString);
        System.out.println(firstCharecter);
        System.out.println(lastCharecter);





    }
}
