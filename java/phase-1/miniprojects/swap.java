//NUMBER SWAP TOOL
/*import java.util.Scanner;
public class swap{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a first number=");
        int first=sc.nextInt();
        System.out.println("enter a second number=");
        int second=sc.nextInt();
        int temp;
        temp=first;
        first=second;
        second=temp;
        System.out.println("after swapping first number="+first);
        System.out.println("after swapping second number="+second);
    }
}*/


import java.util.Scanner;
public class swap{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a first number=");
        int first=sc.nextInt();
        System.out.println("enter a second number=");
        int second=sc.nextInt();
        first=first+second;
        second=first-second;
        first=first-second;
        System.out.println("after swapping first number="+first);
        System.out.println("after swapping second number="+second);
    }
}