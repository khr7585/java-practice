//AREA & PERIMETER CALCULATOR
import java.util.Scanner;
public class area_perimeter{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int choice;
        System.out.println("choose your shape");
        System.out.println("1.RECTANGLE");
        System.out.println("2.CIRCLE");
        System.out.println("3.SQUARE");
        System.out.println("enter your choice=");
        choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("enter length of a rectanglle=");
                double length=sc.nextDouble();
                System.out.println("enter breadth of a rectangle=");
                double breadth=sc.nextDouble();
                // double area=length*breadth;
                System.out.println("area of a rectangle="+(length*breadth));
                // double perimeter=2*(length+breadth);
                System.out.println("perimeter of a rectangle="+(2*(length+breadth)));
                break;
                case 2:
                System.out.println("enter radius of a circle=");
                double radius=sc.nextDouble();
                // double area=3.14*radius*radius;
                System.out.println("area of a circle="+(3.14*radius*radius));
                // double perimeter=2*3.14*radius;
                System.out.println("perimeter of a circle="+(2*3.24*radius));
                break;
                case 3:
                System.out.println("enter side of a square=");
                double side=sc.nextDouble();
                // double area=side*side;
                System.out.println("area of a circle="+(side*side));
                // double perimeter=4*side;
                System.out.println("perimeter of a square="+(4*side));
                break;
                default :
                System.out.println("invalid choice");
        }
    }
}