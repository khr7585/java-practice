import java.util.Scanner;
public class simplecalculator{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number:");
        double a=sc.nextInt();
        System.out.println("enter second number:");
        double b=sc.nextInt();
        System.out.println("choose an operation:");
        System.out.println("+ addition");
        System.out.println("- subtraction");
        System.out.println("* multiplication");
        System.out.println("/ division");
        System.out.println("% modulus");
        System.out.println("select operator:");
        char operator=sc.next().charAt(0);
        double result;
        switch(operator){
            case '+':
                result=a+b;
                System.out.println("addition of a and b is "+result);
                break;
                case '-':
                    result=a-b;
                    System.out.println("subtraction of a and b is "+result);
                    break;
                    case '*':
                        result=a*b;
                        System.out.println("multiplication of a and b is "+result);
                        break;
                        case '/':
                            result=a/b;
                            System.out.println("division of a and b is "+result);
                            break;
                            case '%':
                                result=a%b;
                                System.out.println("modulus of a and b is "+result);
                                break;
                                default:
                                    System.out.println("invalid operator");
        }
        sc.close();
    }
}