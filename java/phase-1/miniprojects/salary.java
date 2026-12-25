//SALARY CALCULATOR 1.INPUT BASIC SALARY 2.HRA 3.DA 4.GROSS
import java.util.Scanner;
public class salary{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter basic salary=");
        int salary=sc.nextInt();
        System.out.println("select type :");
        System.out.println("1.HRA");
        System.out.println("2.DA");
        System.out.println("3.GROSS");
        System.out.println("enter type to calculate=");
        int type=sc.nextInt();
        switch(type){
            case 1:
                System.out.println("enter percentage of hra=");
                double per=sc.nextInt();
                double hra=(per/100)*salary;
                System.out.println("HRA="+hra);
                break;
                case 2:
                System.out.println("enter percentage of da=");
                double perc=sc.nextInt();
                double da=(perc/100)*salary;
                System.out.println("DA="+da);
                break;
                case 3:
                System.out.println("enter hra amount=");
                double hra_a=sc.nextInt();
                System.out.println("enter da amount=");
                double da_a=sc.nextInt();
                double gross=salary+hra_a+da_a;
                System.out.println("gross salary="+gross);
                break;
                default :
                     System.out.println("invalid type");
        }
    }
}