package Sformatacao.Test;

import java.text.DateFormat;
import java.util.Calendar;
import java.util.Locale;

public class LocaleTest01 {
    public static void main(String[] args) {
        Locale localeItaly = new Locale("it", "ITALIANO");
        Locale localeCH = new Locale("it","CHINES");
        Locale localeIndia = new Locale("it","INDIA");
        Locale localeJapao = new Locale("it","JAPAO");
        Locale localHolanda = new Locale("it","HOLANDA");

        Calendar calendar = Calendar.getInstance();
        DateFormat df1 = DateFormat.getDateInstance(DateFormat.FULL, localeItaly);

        System.out.println("Italy"+df1.format(calendar.getTime()));

    }
}
