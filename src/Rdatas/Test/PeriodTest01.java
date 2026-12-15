package Rdatas.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Scanner;

public class PeriodTest01 {
    public static void main(String[] args) {


    LocalDate now = LocalDate.now();
    LocalDate nowAftertwoyears = LocalDate.from(LocalDateTime.now().plusYears(2).plusDays(7));
    Scanner scan = new Scanner(System.in);
    Period p1 = Period.between(now,nowAftertwoyears);
        System.out.println("Digite o mes para saber quantos dias tem a crianca");
    Period p2 = Period.ofWeeks(scan.nextInt());
        System.out.println(p2);
        Period p3 = Period.ofDays(10);
        System.out.println(p3);
        Period p4 = Period.ofMonths(3);
        Period p5 = Period.ofYears(3);
        System.out.println(now.until(now.plusDays(p2.getDays()), ChronoUnit.DAYS));
    }
}
