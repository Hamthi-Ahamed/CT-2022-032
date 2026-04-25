import java.util.Scanner;

public class Q11 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);

        String name, firstName,middleName ,lastName;
        System.out.print("Enter your full Name (first,middle,last):");
        name= scanner.nextLine();

        String[] parts= name.split(" ");
        firstName= parts[0];
        middleName= parts[1];
        lastName= parts[2];
        System.out.println(lastName+", "+ firstName +" "+ middleName.charAt(0));




    }
}
