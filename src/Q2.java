import javax.swing.*;
import java.util.*;

public class Q2 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter Your First Name:");
        String firstName=scanner.next();
        System.out.print("Enter Your Last Name:");
        String lastName=scanner.next();

        JFrame myWindow =new JFrame();
        myWindow.setSize(800,600);
        myWindow.setTitle(firstName +" " + lastName);
        myWindow.setVisible(true);

    }
}
