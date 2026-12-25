// 1.CHECK WHETHER A NUMBER IS POSITIVE OR NEGATIVE
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a integer=");
        int a=sc.nextInt();
        if(a<0){
            System.out.println("it is a negative number");
        }
        else if(a>0){
            System.out.println("it is a positive number");
        }
        else{
            System.out.println("it is neither positive nor negative");
        }
    }
}*/


// 2. CHECK WHETHER A NUMBER IS EVEN OR ODD
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a integer=");
        int a=sc.nextInt();
        if(a%2==0){
            System.out.println("it is a even number");
        }
        else{
            System.out.println("it is a odd number");
        }
    }
}*/


// 3.check whether a number is greater among two numbers
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a first integer=");
        int a=sc.nextInt();
        System.out.println("enter a second integer=");
        int b=sc.nextInt();
        int number=20;
        if(number>a && number>b){
            System.out.println("number is greater among two numbers");
        }
        else{
            System.out.println("number is not greater among two numbers");
        }
    }
}*/


// 4.check whether a student passes or failed
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a subject marks=");
        int marks=sc.nextInt();
        if(marks>=35 && marks<=100){
            System.out.println("student passed");
        }else if(marks>100){
            System.out.println("not defined");
        }else{
            System.out.println("student failed");
        }
    }
}*/


// 5.check whether a number is divisible by 5 and 11
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number=");
        int number=sc.nextInt();
        if(number%5==0 && number%11==0){
            System.out.println("it is divisible by both 5 and 11");
        }
        else if(number%5==0){
            System.out.println("it is divisible by 5");
        }
        else if(number%11==0){
            System.out.println("it is divisible by 11");
        }else{
            System.out.println("it is not divisible by both 5 and 11");
        }
    }
}*/


// 6.CHECK WHETHER A YEAR IS A LEAP YEAR
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a year=");
        int year=sc.nextInt();
        if(year%4==0){
            System.out.println("it is a leap year");
        }else{
            System.out.println("it is not a leap year");
        }
    }
}*/


// 7.CHECK WHETHER A PERSON IS ELIGIBLE TO VOTE
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your age=");
        int age=sc.nextInt();
        if(age>=18){
            System.out.println("the person is eligible to vote");
        }else{
            System.out.println("the person not eligible to vote");
        }
    }
}*/


// 8.FIND LARGEST AMONG THREE NUMBERS
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number=");
        int first=sc.nextInt();
        System.out.println("enter second number=");
        int second=sc.nextInt();
        System.out.println("enter third number=");
        int third=sc.nextInt();
        if(first>second && first>third){
            System.out.println("first number is largest among three numbers");
        }else if(second>first && second>third){
            System.out.println("second number is largest among three numbers");
        }else{
            System.out.println("third number is largest among three numbers");
        }
    }
}*/


// 9.CHECK WHETHER A CHARACTER IS A VOWEL OR CONSONANT
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a character=");
        char alpha=sc.next().charAt(0);
        if(alpha=='a' || alpha=='e' || alpha=='i' || alpha=='o' || alpha=='u' || alpha=='A' || alpha=='E' || alpha=='I' || alpha=='O' || alpha=='U'){
            System.out.println("character is a vowel");
        }else if((alpha>='a' && alpha<='z') || (alpha>='A' && alpha<='Z')){
            System.out.println("character is a consoanant");
        }else{
            System.out.println("it is not a character");
        }
    }
}*/


// 10.CHECK WHETHER A NUMBER IS A TWO-DIGIT NUMBER
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number=");
        int number=sc.nextInt();
        if(number<-9 && number>-100){
            System.out.println("it is a two digit number");
        }else if(number>9 && number<100){
            System.out.println("it is a two digit number");
        }else{
            System.out.println("it is not a two digit number");
        }
    }
}*/


// 11.DISPLAY GRADE BASED ON MARKS
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your marks=");
        int marks=sc.nextInt();
        if(marks>=40 && marks<50){
            System.out.println("GRADE=E");
        }else if(marks>=50 && marks<60){
            System.out.println("GRADE=D");
        }else if(marks>=60 && marks<70){
            System.out.println("GRADE=C");
        }else if(marks>=70 && marks<80){
            System.out.println("GRADE=B");
        }else if(marks>=80 && marks<90){
            System.out.println("GRADE=A");
        }else if(marks>=90 && marks<=100){
            System.out.println("GRADE=S");
        }else if(marks>=0 && marks<40){
            System.out.println("GRADE=F");
        }else{
            System.out.println("grade not define");
        }
    }
}*/


// 12.ELECTRICITY BILL CALCULATION BASED ON UNIT SLABS
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter current units=");
        int cur=sc.nextInt();
        System.out.println("enter previous units=");
        int pre=sc.nextInt();
        int units=cur-pre;
        System.out.println("no.of units="+units);
        int bill;
        if(units<=50){
            bill=units*2;
            System.out.println("bill="+bill);
        }else if(units<=100){
            bill=50*2+(units-50)*3;
            System.out.println("bill="+bill);
        }else if(units<=150){
            bill=50*2+50*3+(units-100)*5;
            System.out.println("bill="+bill);
        }else{
            bill=50*2+50*3+50*5+(units-150)*7;
            System.out.println("bill="+bill);
        }
    }
}*/


// 13.FIND BONUS AMOUNT BASED ON SALARY RANGE
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a salary=");
        int salary=sc.nextInt();
        System.out.println("enter the percentage of bonus=");
        int bonus=sc.nextInt();
        double bonusamount=salary*(bonus/100.0);
        System.out.println("bonus amount="+bonusamount);
    }
}*/


// 14.PRINT DAY NAME BASED ON DAY NUMBER(1-7)
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("choose a day number:");
        System.out.println("1");
        System.out.println("2");
        System.out.println("3");
        System.out.println("4");
        System.out.println("5");
        System.out.println("6");
        System.out.println("7");
        System.out.println("enter a day number:");
        int day=sc.nextInt();
        switch(day){
            case 1:
                System.out.println("SUNDAY");
                break;
                case 2:
                    System.out.println("MONDAY");
                    break;
                    case 3:
                        System.out.println("TUESDAY");
                        break;
                        case 4:
                            System.out.println("WEDNESDAY");
                            break;
                            case 5:
                                System.out.println("THURSDAY");
                                break;
                                case 6:
                                    System.out.println("FRIDAY");
                                    break;
                                    case 7:
                                        System.out.println("SATURDAY");
                                        break;
                                        default:
                                            System.out.println("not define");
        }
    }
}*/


// 15.FIND GROSS SALARY USING DIFFERENT ALLOWANCES
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a salary=");
        int salary=sc.nextInt();
        System.out.println("enter a percentage of hra=");
        int hrap=sc.nextInt();
        System.out.println("enter a percentage of da=");
        int dap=sc.nextInt();
        double hra=(hrap/100.0)*salary;
        double da=(dap/100.0)*salary;
        double gross=salary+hra+da;
        System.out.println("gross salary="+gross);
    }
}*/


// 16.SIMPLE CALCULATOR USING SWITCH
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a first number=");
        int a=sc.nextInt();
        System.out.println("enter a second number=");
        int b=sc.nextInt();
        System.out.println("choose an operation");
        System.out.println("addition='+'");
        System.out.println("subtraction='-'");
        System.out.println("multiplication='*'");
        System.out.println("division='/'");
        System.out.println("modulus='%'");
        System.out.println("select an operator=");
        char operator=sc.next().charAt(0);
        double result;
        switch(operator){
            case '+':
                result=a+b;
                System.out.println("addition(a+b)="+result);
                break;
                case '-':
                    result=a-b;
                    System.out.println("subtraction(a-b)="+result);
                    break;
                    case '*':
                        result=a*b;
                        System.out.println("multiplication(a*b)="+result);
                        break;
                        case '/':
                            result=a/b;
                            System.out.println("division(a/b)="+result);
                            break;
                            case '%':
                                result=a%b;
                                System.out.println("modulus(a%b)="+result);
                                break;
                                default:
                                    System.out.println("not define");                            
        }
    }
}*/


// 17.PRINT DAY OF THE WEEK USING SWITCH
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("choose a day number:");
        System.out.println("1");
        System.out.println("2");
        System.out.println("3");
        System.out.println("4");
        System.out.println("5");
        System.out.println("6");
        System.out.println("7");
        System.out.println("enter a day number:");
        int day=sc.nextInt();
        switch(day){
            case 1:
                System.out.println("SUNDAY");
                break;
                case 2:
                    System.out.println("MONDAY");
                    break;
                    case 3:
                        System.out.println("TUESDAY");
                        break;
                        case 4:
                            System.out.println("WEDNESDAY");
                            break;
                            case 5:
                                System.out.println("THURSDAY");
                                break;
                                case 6:
                                    System.out.println("FRIDAY");
                                    break;
                                    case 7:
                                        System.out.println("SATURDAY");
                                        break;
                                        default:
                                            System.out.println("not define");
        }
    }
}*/


// 18.PRINT MONTH NAME USING MONTH NUMBER
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("choose a number");
        System.out.println("1.JANUARY");
        System.out.println("2.FEBRUARY");
        System.out.println("3.MARCH");
        System.out.println("4.APRIL");
        System.out.println("5.MAY");
        System.out.println("6.JUNE");
        System.out.println("7.JULY");
        System.out.println("8.AUGUST");
        System.out.println("9.SEPTEMBER");
        System.out.println("10.OCTOBER");
        System.out.println("11.NOVEMBER");
        System.out.println("12.DECEMBER");
        System.out.println("enter a number:");
        int number=sc.nextInt();
        switch(number){
            case 1:
                System.out.println("JANUARY");
                break;
                case 2:
                    System.out.println("FEBRUARY");
                    break;
                    case 3:
                        System.out.println("MARCH");
                        break;
                        case 4:
                            System.out.println("APRIL");
                            break;
                            case 5:
                                System.out.println("MAY");
                                break;
                                case 6:
                                    System.out.println("JUNE");
                                    break;
                                    case 7:
                                        System.out.println("JULY");
                                        break;
                                        case 8:
                                            System.out.println("AUGUST");
                                            break;
                                            case 9:
                                                System.out.println("SEPTEMBER");
                                                break;
                                                case 10:
                                                    System.out.println("OCTOBER");
                                                    break;
                                                    case 11:
                                                        System.out.println("NOVEMBER");
                                                        break;
                                                        case 12:
                                                            System.out.println("DECEMBER");
                                                            break;
                                                            default:
                                                                System.out.println("invalid choose");
        }

    }
}*/


// 19.MENU-DRIVEN AREA CALCULATOR
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("choose a menu");
        System.out.println("1.area of circle");
        System.out.println("2.area of rectangle");
        System.out.println("3.area of square");
        System.out.println("enter a menu:");
        int menu=sc.nextInt();
        switch(menu){
            case 1:
                System.out.println("enter a radius of a circle:");
                int r=sc.nextInt();
                System.out.println("area of a circle="+(3.14*r*r));
                break;
                case 2:
                    System.out.println("enter a length of a rectangle:");
                    int length=sc.nextInt();
                    System.out.println("enter a breadth of a rectangle: ");
                    int breadth=sc.nextInt();
                    System.out.println("area of a reactangle="+(length*breadth));
                    break;
                    case 3:
                        System.out.println("enter a side of a square:");
                        int side=sc.nextInt();
                        System.out.println("area of a square="+(side*side));
                        break;
                        default:
                            System.out.println("invalid choose");
        }
    }
}*/


// 20.CONVERT UNITS USING SWITCH
/*import java.util.Scanner;
public class problem{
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
}*/


// 21.PRINT NUMBERS FROM 1 TO 10
/*public class problem{
    public static void main(String[] args){
        for(int i=1;i<=10;i++){
            System.out.println(i);
        }
    }
}*/


// 22.PRINT NUMBERS FROM 10 TO 1
/*public class problem{
    public static void main(String[] args){
        for(int i=10;i>=1;--i){
            System.out.println(i);
        }
    }
}*/


// 23.PRINT ALL EVEN NUMBERS BETWEEN 1 AND 100
/*public class problem{
    public static void main(String[] args){
        for(int i=1;i<=100;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }
    }
}*/


// 24.PRINT MULTIPLICATION TABLE OF A NUMBER
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number for multiplication:");
        int num=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(num+"*"+i+"="+(num*i));
        }
    }
}*/


// 25.FIND SUM OF FIRST N NATURAL NUMBERS
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number of first natural numbers:");
        int num=sc.nextInt();
        int sum=(num*(num+1))/2;
        System.out.println("sum of given first natural numbers is "+sum);
    }
}*/


// 26.FIND FACTORIAL OF A NUMBER
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a natural number:");
        int num=sc.nextInt();
        long fact=1;
        for(int i=1;i<=num;i++){
            fact=fact*i;
        }
        System.out.println("factorial of a number="+fact);
    }
}*/


// 27.COUNT NUMBER OF DIGITS IN A NUMBER
import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int num=sc.nextInt();
        for(int i=0;i<=num.length();i++){
            System.out.println(i);
        }
    }
}