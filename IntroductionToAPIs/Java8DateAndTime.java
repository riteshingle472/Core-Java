package IntroductionToAPIs;

import java.time.*;
public class Java8DateAndTime {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();
        System.out.println(date);

        LocalTime time = LocalTime.now();
        System.out.println(time);

        int day = date.getDayOfMonth();
        int month = date.getMonthValue();
        int yearr = date.getYear();

        int hour = time.getHour();
        int min = time.getMinute();
        int sec = time.getSecond();

        System.out.println("Today date : "+day+"/"+month+"/"+yearr);
        System.out.println("Time : "+hour+"/"+min+"/"+sec);
    }
}
