//STORE STUDENT NAME,ROLL NUBER,MARKS AND CALCULATE TOTAL & AVERAGE THEN DISPLAY GRADE
import java.util.Scanner;
public class stu_details_system{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter student name:");
        String name=sc.nextLine();
        System.out.println("enter student roll number:");
        int rollnumber=sc.nextInt();
        System.out.println("enter student maths marks:");
        double maths=sc.nextInt();
        System.out.println("enter student physics marks:");
        double physics=sc.nextInt();
        System.out.println("enter student beee marks:");
        double beee=sc.nextInt();
        System.out.println("enter student graphics marks:");
        double graphics=sc.nextInt();
        System.out.println("enter student chemistry marks:");
        double chemistry=sc.nextInt();
        System.out.println("enter student it marks:");
        double it=sc.nextInt();
        double total=maths+physics+beee+graphics+chemistry+it;
        System.out.println("total marks="+total);
        double avg=total/6.0;
        System.out.println("average marks="+avg);
        if(maths>35 & physics>35 & beee>35 & chemistry>35 & graphics>35 & it>35 maths<=100 & physics<=100 & beee<=100 & chemistry<=100 & graphics<=100 & it<=100){
            System.out.println("student pass");
        }
        if else(total>200){
             System.out.println("grade='S'");
        }
        else{
            System.out.println("student fail");
        }
    }
}
