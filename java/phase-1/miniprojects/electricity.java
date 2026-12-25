//ELECTRICITY BILL GENERATOR
import java.util.Scanner;
public class electricity{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a current readings=");
        double current=sc.nextDouble();
        System.out.println("enter a previous readings=");
        double pre=sc.nextDouble();
        double units=current-pre;
        System.out.println("total units="+units);
        double bill=0;
        if(units<=50){
            bill=units*2;
        }
        else if(units<=100){
            bill=(50*2)+(units-50)*3;
        }
        else if(units<=200){
            bill=(50*2)+(50*3)+(units-100)*5;
        }
        else{
            bill=(50*2)+(50*3)+(100*5)+(units-200)*7;
        }
        System.out.println("total electricity bill="+bill);
    }
}