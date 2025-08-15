package IntroductionToAPIs;

import java.util.Date;
public class DateAndTimeAPI {
    public static void main(String[] args) {
        Date d = new Date();
        long timeInMs = d.getTime();
        System.out.println(d);
        System.out.println("Time "+timeInMs);

        java.sql.Date d1 = new java.sql.Date(timeInMs); // yaha pe java 1 jan 1970 se time ko 
        System.out.println(d1);  // khud hi cconvet kar ke date nikal leti hai
        
    }
}
