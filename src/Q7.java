import java.text.SimpleDateFormat;
import java.util.Date;
public class Q7 {
    public static void main(String[] args) {
        Date current= new Date();

        SimpleDateFormat sdf;
        sdf=new SimpleDateFormat("hh:mm:ss a");
        System.out.println(sdf.format(current));

    }
}
