package Rdatas.Test;


import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAdjuster;

class ObterProximoDiaUtil implements TemporalAdjuster {

    @Override
    public Temporal adjustInto(Temporal temporal) {
        DayOfWeek dayOfWeeka = DayOfWeek.of(temporal.get(ChronoField.DAY_OF_WEEK));
        int addDay;
        switch (dayOfWeeka){
            case MONDAY,TUESDAY,WEDNESDAY,SUNDAY:  addDay = 1; break;
            case THURSDAY: addDay = 4; break;
            case FRIDAY: addDay = 3; break;
            case SATURDAY: addDay = 2; break;
            default: addDay = 0;
        }
        return temporal.plus(addDay, ChronoUnit.DAYS);
    }
}


public class TemporalAdjusterTest02 {
    public static void main(String[] args) {
        LocalDate now = LocalDate.now();
        now=LocalDate.now().with(new ObterProximoDiaUtil());
        System.out.println(now);
        System.out.println(now.getDayOfWeek());
    }
}
