import java.util.*;

public class Q3 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter First Name:");
        String firstName=scanner.next();
        System.out.print("Enter Middle Name:");
        String middleName=scanner.next();
        System.out.print("Enter Last Name:");
        String lastName=scanner.next();

        System.out.println(firstName +" "+ middleName.substring(0,1)+"."+ lastName);
    }
}
