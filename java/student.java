import java.util.*;
public class student {
    Scanner sc=new Scanner(System.in);
    String name;
    int chem;
    int phy;
    int math;
    int marks;
    int total(){
        marks=chem+phy+math;
        return marks;
    }
    void studentName(){
    System.out.println("Enter student name:");
    name=sc.nextLine();
    }
    void display()
    {
        int t=total();
        System.out.println("student name- "+name+" total marks- "+t);
    }
    public static void main (String[] args) {
        System.out.println("hello, world!");
        
        student s1= new student();
        s1.studentName();
        s1.chem=80;
        s1.phy=78;
        s1.math=97;
        System.out.println(s1.total());
        s1.display();
        
    }
}
