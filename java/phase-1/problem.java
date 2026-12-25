// PHASE1
//1.PRINT HELLO JAVA ON THE SCREEN
/*public class problem{
    public static void main(String[] args){
        System.out.println("HELLO JAVA");
    }
}*/


//2.PRINT YOUR NAME,AGE AND CITY ON SEPARATE LINES
/*public class problem{
    public static void main(String[] args){
        System.out.println("NAME:HEMANTH REDDY K");
        System.out.println("AGE:20");
        System.out.println("CITY:MADANAPALLI");
    }
}*/


/*3.PRINT THE FOLLOWING PATTERN
           *****
           *****
           *****
           */
/*public class problem{
    public static void main(String[] args){
        int a=3;
        for(int i=0;i<3;i++){
            System.out.println("*****");
        }
    }
}*/


//4.STORE AND PRINT STUDENT NAME,ROLL NUMBER,MARKS AND GRADE
/*public class problem{
    public static void main(String[] args){
        String name="HEMANTH";
        int rollnumber=570;
        float marks=95.5f;
        char grade='S';
        System.out.println("Name:"+name);
        System.out.println("Roll Number:"+rollnumber);
        System.out.println("Marks:"+marks);
        System.out.println("Grade:"+grade);
    }
}*/


//5.STORE TWO INTEGERS AND PRINT THEIR SUM
/*public class problem{
    public static void main(String[] args){
        int a=75,b=85;
        System.out.println("SUM="+(a+b));
    }
}*/


//6.STORE LENGTH AND BREADTH AND FIND AREA OF RECTANGLE
/*public class problem{
    public static void main(String[] args){
        float length=25.52f,breadth=30.77f;
        float area=length*breadth;
        System.out.println("area of rectangle:"+area+" squarefeet");
    }
}*/


//7.STORE RADIUS AND FIND AREA OF CIRCLE
/*public class problem{
    public static void main(String[] args){
        float radius=4.4f;
        double area=3.14*radius*radius;
        System.out.println("area of CIRCLE:"+area+" squarefeet");
    }
}*/


//8.STORE TEMPERATURE IN CELSIUS AND CONVERT TO FAHRENHEIT
/*public class problem{
    public static void main(String[] args){
        double celsius=25;
        double fahrenheit=(celsius*9/5)+32;
        System.out.println("fahrenheit:"+fahrenheit);
    }
}*/


//9.READ TWO NUMBERS AND FIND:ADDITION,SUBTRACTION,MULTIPLICATION,DIVISION,MODULUS
/*public class problem{
    public static void main(String[] args){
        int a=6,b=7;
        System.out.println("addition:"+(a+b));
        System.out.println("subtraction:"+(a-b));
        System.out.println("multiplication:"+(a*b));
        System.out.println("division:"+(a/b));
        System.out.println("modulus:"+(a%b));
    }
}*/


//10.FIND SIMPLE INTERERST
/*public class problem{
    public static void main(String[] args){
        int p=1000,r=12,t=1/2,si;
        si=(p*t*r)/100;
        System.out.println("SIMPLE INTERERST="+si);
    }
}*/


//11.FIND AVERAGE OF THREE NUMBERS
/*public class problem{
    public static void main(String[] args){
        int a=4,b=8,c=5,avg;
        avg=(a+b+c)/3;
        System.out.println("average="+avg);
    }
}*/


//12.FIND SQUARE AND CUBE OF A NUMBER
/*public class problem{
    public static void main(String[] args){
        int s=4,square,cube;
        square=s*s;
        cube=s*s*s;
        System.out.println("square of a number s="+square);
        System.out.println("cube of a number s="+cube);
    }
}*/


//13.CHECK WHETHER A NUMBER IS GREATER THAN 100
/*public class problem{
    public static void main(String[] args){
        int number=175;
        if(number>100){
            System.out.println("number is greater than 100");
        }
        else{
            System.out.println("number is not greater than 100");
        }
    }
}*/


//14.COMPARE TWO NUMBERS AND PRINT WHICH IS GREATER
/*public class problem{
    public static void main(String[] args){
        int a=10,b=20,max;
        max=(a>b) ? a : b ;
        System.out.println("greater number is="+max);
    }
}*/


//15.CHECK WHETHER TWO NUMBERS ARE EQUAL OR NOT
/*public class problem{
    public static void main(String[] args){
        int a=4,b=4;
        if(a==4 & b==4){
            System.out.println("given numbers are equal");
        }
        else{
            System.out.println("given numbers are not equal");
        }
    }
}*/


//16.CHECK WHETHER A PERSON IS ELIGIBLE TO VOTE
/*public class problem{
    public static void main(String[] args){
        int age=10;
        if(age>18){
            System.out.println("person is eligible for vote");
        }
        else{
            System.out.println("person is not eligible for vote");
        }
    }
}*/


//17.CHECK WHETHER A NUMBER LIES BETWEEN 1 AND 50
/*public class problem{
    public static void main(String[] args){
        int n=75;
        if(n>=1 && n<=50){
            System.out.println("given number is lies between 1 and 50");
        }
        else{
            System.out.println("given number is  not lies between 1 and 50");
        }
    }
}*/


//18.CHECK WHETHER A STUDENT PASSED (MARKS >=35)
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter student marks:");
        int marks=sc.nextInt();
        if(marks>=35 && marks<=100){
            System.out.println("student passed");
        }
        else if(marks>100){
            System.out.println("marks not suitable");
        }
        else{
            System.out.println("student fail");
        }
    }
}*/


//19.DEMONSTRATE USE OF *=,+=,-=,%=,/=
/*public class problem{
    public static void main(String[] args){
        int a=1;
        System.out.println("multipling with 2 is:"+(a*=2));
        System.out.println("adding 4 is:"+(a+=4));
        System.out.println("subtract 5 is:"+(a-=5));
        System.out.println("modulus of 8 is:"+(a%=8));
        System.out.println("division of 7 is:"+(a/=7));
    }
}*/


//20.INCREASE A NUMBER BY 10 USING ASSIGNMENT ORDER
/*public class problem{
    public static void main(String[] args){
        int a=10;
        System.out.println("increasing a number by adding 10 is:"+(a+=10));
    }
}*/


//21.CONVERT INT TO DOUBLE
/*public class problem{
    public static void main(String[] args){
        int a=10;
        double b=a;
        System.out.println(b);
    }
}*/


//22.convert double to int
/*public class problem{
    public static void main(String[] args){
        double a=5.67;
        int b=(int)a;
        System.out.println(b);
    }
}*/


//23.cconvert char to int
/*public class problem{
    public static void main(String[] args){
        char a='7';
        int b=a;
        System.out.println(b);
    }
}*/


//24.READ AND PRINT NAME,AGE,AND PHONE NUMBER
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your name:");
        String name=sc.nextLine();
         System.out.println("enter your phone number:");
        String phonenumber=sc.nextLine();
        System.out.println("enter your age:");
        int age=sc.nextInt();
        System.out.println("name="+name);
        System.out.println("age="+age);
        System.out.println("phonenumber="+phonenumber);
    }
}*/


//25.READ TWO NUMBERS AND SWAP THEM
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a first number:");
        int a=sc.nextInt();
        System.out.println("enter second number:");
        int b=sc.nextInt();
        int temp;
        temp=a;
        a=b;
        b=temp;
        System.out.println("after swapping 'a' value is:"+a);
        System.out.println("after swapping 'b' value is:"+b);
    }
}*/


//26.READ MARKS AND CALCULATE TOTAL AND AVERAGE
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter maths marks:");
        int math=sc.nextInt();
        System.out.println("enter physics marks:");
        int phy=sc.nextInt();
        System.out.println("enter chemistry marks:");
        int chem=sc.nextInt();
        int total=math+phy+chem;
        System.out.println("total marks="+total);
        float avg=total/3;
        System.out.println("average="+avg);
    }
}*/


//27.FIND PERIMETER OF A RECTANGLE
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter length of a rectangle:");
        int length=sc.nextInt();
        System.out.println("enter breadth of a rectangle:");
        int breadth=sc.nextInt();
        float perimeter=2*(length+breadth);
        System.out.println("perimeter of a rectangle is "+perimeter);
    }
}*/


//28.CONVERT DAYS INTO YEARS,WEEKS AND DAYS
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no.of days=");
        int days=sc.nextInt();
        double years=days/365.0;
        System.out.println("no.of years="+years);
        double weeks=days/7.0;
        System.out.println("no.of weeks="+weeks);
    }
}*/


//29.CONVERT SECONDS INTO HOURS,MINUTES AND SECONDS
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no.of seconds=");
        int sec=sc.nextInt();
        double min=sec/60.0;
        System.out.println("no.of minutes="+min);
        double hours=min/60.0;
        System.out.println("no.of hours="+hours);
    }
}*/


//30.FIND GROSS SALARY USING BASIC SALARY
/*import java.util.Scanner;
public class problem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter basic salary=");
        int salary=sc.nextInt();
        System.out.println("enter hra percentage=");
        int hrap=sc.nextInt();
        System.out.println("enter da percentage=");
        int dap=sc.nextInt();
        float hra,da;
        hra=(hrap/100.0f)*salary;
        da=(dap/100.0f)*salary;
        double gross=salary+hra+da;
        System.out.println("gross salary is "+gross);
    }
}*/