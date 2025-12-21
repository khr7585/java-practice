//SIMPLE INTEREST CALCULATOR 
import java.util.Scanner;
public class interest{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter principal amount=");
        int amount=sc.nextInt();
        System.out.println("enter rate of interest=");
        int interest=sc.nextInt();
        System.out.println("enter time period in years=");
        double time=sc.nextDouble();
        double SI=(amount*interest*time)/100;
        System.out.println("simple innterest amount="+SI);
    }
}