//BASIC USER INFORMATION APP
import java.util.Scanner;
public class user{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter name of the user:");
        String name=sc.nextLine();
        System.out.println("enter user age:");
        int age=sc.nextInt();// ""
        sc.nextLine();
        System.out.println("enter user phonenumber:");
        String pnumber=sc.nextLine();
        System.out.println("NAME="+name);
        System.out.println("AGE="+age);
        System.out.println("PHONE NUMBER="+pnumber);
    }
}
