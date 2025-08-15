package OOPs.College;

import java.util.Scanner;

public class CollegeInJava {
    Scanner sc = new Scanner(System.in);

    private StringBuilder clgName;
    private StringBuilder course;
    private double duration;
    private double fees;

    public CollegeInJava(){

    }
    public CollegeInJava(StringBuilder clgName, StringBuilder course, double duration, double fees){
        this.clgName = clgName;
        this.course = course;
        this.duration = duration;
        this.fees = fees;
    }

    public void display(){
        System.out.println("College Name : "+clgName);
        System.out.println("Course : "+course);
        System.out.println("Duration : "+duration);
        System.out.println("Fees : "+fees);
    }

    public StringBuilder getclgName(){
        return clgName;
    }
    public StringBuilder getcourse(){
        return course;
    }
    public double getduration(){
        return duration;
    }
    public double getfees(){
        return fees;
    }

    public void setclgName(StringBuilder clgName){
        this.clgName = clgName;
    }

    public void setcourse(StringBuilder course){
        this.course = course;
    }

    public void setduration(double duration){
        this.duration = duration;
    }

    public void setfees(double fees){
        this.fees = fees;
    }
}
