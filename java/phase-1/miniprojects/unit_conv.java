//UNIT CONVERTER
import java.util.Scanner;
public class unit_conv{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("choose type of converter:");
        System.out.println("1.LENGTH");
        System.out.println("2.WEIGHT");
        System.out.println("3.DISTANCE");
        System.out.println("enter type of converter=");
        int type=sc.nextInt();
        switch(type){
            case 1:
                System.out.println("choose a length converter:");
                System.out.println("1.meter to centimeter");
                System.out.println("2.centimeter to meter");
                System.out.println("enter a length converter:");
                int case1=sc.nextInt();
                switch(case1){
                    case 1:
                        System.out.println("enter length in meter =");
                        double meter=sc.nextDouble();
                        double centimeter=meter*100.0;
                        System.out.println("length in centimeter="+centimeter);
                        break;
                        case 2:
                        System.out.println("enter length in centimeter =");
                        double centi=sc.nextDouble();
                        double metr=centi/100.0;
                        System.out.println("length in meter="+metr);
                        break;           
                        default :
                        System.out.println("inavlid choose");
                }
                break;
                case 2:
                    System.out.println("choose a weight converter:");
                    System.out.println("1.kilograms to grams");
                    System.out.println("2.grams to kilograms");
                    System.out.println("enter a weight converter:");
                    int case2=sc.nextInt();
                    switch(case2){
                        case 1:
                        System.out.println("enter a weight in kilograms=");
                        double kilograms=sc.nextDouble();
                        double grams=kilograms*1000.0;
                        System.out.println("weight in grams="+grams);
                        break;
                        case 2:
                        System.out.println("enter a weight in grams=");
                        double gm=sc.nextDouble();
                        double kg=gm/1000.0;
                        System.out.println("weight in kilograms="+kg);
                        break;           
                        default :
                        System.out.println("inavlid choose");
                    }
                    break;
                    case 3:
                    System.out.println("choose a distance converter:");
                    System.out.println("1.kilometer to meters");
                    System.out.println("2.meters to kilometer");
                    System.out.println("enter a distance converter:");
                    int case3=sc.nextInt();
                    switch(case3){
                      case 1:
                        System.out.println("enter a distance in kilometer=");
                        double kilometer=sc.nextDouble();
                        double meters=kilometer*1000.0;
                        System.out.println("distance in meters="+meters);
                        break;
                        case 2:
                        System.out.println("enter a distance in meters=");
                        double meter=sc.nextDouble();
                        double km=meter/1000.0;
                        System.out.println("distance in kilometers="+km);
                        break;           
                        default :
                        System.out.println("inavlid choose");
                    }
                    break;
                    default :
                    System.out.println("invalid type");
        }
    }
}