import javax.swing.*;
import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter Wide Pixels:");
        int w= scanner.nextInt();
        System.out.print("Enter High Pixels:");
        int h= scanner.nextInt();
        System.out.print("Enter Title of Frame:");
        String title= scanner.next();

        JFrame myWindow =new JFrame();
        myWindow.setSize(w,h);
        myWindow.setTitle(title);
        myWindow.setVisible(true);
    }
}
