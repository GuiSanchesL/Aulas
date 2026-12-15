package Rdatas.Test;

import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoUnit;

public class MiniDesafio01 {
    public static void main(String[] args){
        LocalDate localDate = LocalDate.now();
        LocalDate fimde = LocalDate.of(2026,12,31);
        System.out.println(ChronoUnit.DAYS.between(localDate,fimde));


    }
}
