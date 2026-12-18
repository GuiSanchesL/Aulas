package Rdatas.Test;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Scanner;

public class TemporalAdjusterTest01 {
    public static void main(String[] args) {
        LocalDate data = LocalDate.now();


        if (data.getDayOfWeek() == DayOfWeek.MONDAY || data.getDayOfWeek() == DayOfWeek.TUESDAY || data.getDayOfWeek() == DayOfWeek.WEDNESDAY || data.getDayOfWeek() == DayOfWeek.SUNDAY) {
            data = data.plusDays(1);
            System.out.println(data);
        } else if (data.getDayOfWeek() == DayOfWeek.THURSDAY) {
            data = data.plusDays(4);
            System.out.println(data);
        } else if (data.getDayOfWeek() == DayOfWeek.FRIDAY) {
            data = data.plusDays(3);
            System.out.println(data);
        } else if (data.getDayOfWeek() == DayOfWeek.SATURDAY) {
            data = data.plusDays(2);
            System.out.println(data);
        }
    }
}