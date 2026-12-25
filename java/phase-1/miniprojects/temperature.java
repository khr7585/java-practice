//CONVERT CELSIUS TO FAHRENHEIT
//CONVERT FAHRENHEIT TO CELSIUS
import java.util.Scanner;
public class temperature{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter temperature in celsius:");
        int cel=sc.nextInt();
        double fahrenheit=(cel*9/5)+32;
        System.out.println("FAHRENHEIT="+fahrenheit);
        System.out.println("enter temperature in fahrenheit:");
        int fah=sc.nextInt();
        double celsius=(fah-32)*5/9;
        System.out.println("CELSIUS="+celsius);
    }
}