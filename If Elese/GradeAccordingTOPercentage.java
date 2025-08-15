import java.util.*;
public class GradeAccordingTOPercentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of Physics ");
        int Physics = sc.nextInt();
        System.out.println("Enter the number of Chemistry ");
        int chemistry = sc.nextInt();
        System.out.println("Enter the number of Biology ");
        int biology = sc.nextInt();
        System.out.println("Enter the number of Hindi ");
        int english = sc.nextInt();
        System.out.println("Enter the number of English ");
        int hindi = sc.nextInt();

        System.out.println();

        int total = (Physics+chemistry+biology+english+hindi);
        int percentage = total/5;

        if(percentage>91){
            System.out.println("Excellent");
        }else if(percentage>81 && percentage<90){
            System.out.println("Very Good");
        }else if(percentage>71 && percentage<80){
            System.out.println("Good");
        }else if(percentage>61 && percentage<70){
            System.out.println("Can you do better");
        }else if(percentage>51 && percentage<60){
            System.out.println("Work Hard");
        }else if(percentage>41 && percentage<50){
            System.out.println("Need improvement");
        }else if(percentage<40){
            System.out.println("Fail");
        }

        System.out.println();

        System.out.println("Total Number = "+total);
        System.out.println("Percentage = "+percentage+"%");
        sc.close();
    }
}
