package Collection;

import java.util.*;

public class ComparatorInJava {
    public static void main(String[] args) {
        Student s1 = new Student("Ritesh", 18, 68);
        Student s2 = new Student("Raju", 17, 61);
        Student s3 = new Student("Akash", 18, 57);

        ArrayList<Student>al = new ArrayList<>();    
        al.add(s1);    
        al.add(s2);    
        al.add(s3);    
        


        
        //Alpha a = new Alpha();

        /*Comparator <Student> com =(Student a,Student b)->{
            if(a.mark > b.mark){
                return 1;
            }
            else{
                return -1;
            }
        };*/

        Collections.sort(al, (Student a,Student b)->{
            if(a.mark > b.mark){
                return 1;
            }
            else{
                return -1;
            }
        });
        System.out.println(al);
        Collections.sort(al);
        System.out.println(al);
    }
}

class Student implements Comparable<Student>{
    String name;
    int age;
    int mark;

    public Student(String name,int age,int mark){
        this.name = name;
        this.age = age;
        this.mark = mark;
    }

    public String getname(){
        return name;
    }

    public int getage(){
        return age;
    }

    public int getmark(){
        return mark;
    }

    public String toString(){
        return " "+name+",  "+age+",  "+mark;
    }

    public int compareTo(Student x){
        if(this.age > x.age)
            return 1;
        else
            return -1;
    }
}

class Alpha implements Comparator<Student>{
    public int compare(Student a,Student b){
        if(a.age > b.age){
            return 1;
        }
        else{
            return -1;
        }
    }
}