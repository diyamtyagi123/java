import java.text.NumberFormat;
import java.util.Locale;

public class formatingNumber {
    public static void main(String[] args) {
        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);
        String result = currency.format(25362642);
        System.out.println(result);

        String res = NumberFormat.getPercentInstance().format(0.8);
        System.out.println(res);
    }
}
