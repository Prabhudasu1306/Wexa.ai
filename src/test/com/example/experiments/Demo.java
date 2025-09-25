import java.util.Date;

public class Demo {

    public static void main(String[] args) {
        Date date = new Date();
        date.toString().replace(" ","_").replace(":","");
    }
}
