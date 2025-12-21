// FIRST CODE
/*public class practice{
    public static void main(String[] args){
            System.out.println("hemanth");
    }
}*/


// VARIABLES
/*public class practice{
    public static void main(String[] args){
        // DECLARING VARIABLE
        int a=10;
        // ACCESING VARIABLE
        System.out.println(a);
    }
}*/


// DATATYPES
/*public class practice{
    public static void main(String[] args){
        int a=1;
        short b=56;
        byte c=4;
        long e=412345;

        float f=7.585f;
        double d=7.032435d;

        char h='a';

        boolean k=true;
        boolean r=false;

        System.out.println("integer:"+a);
        System.out.println("short:"+b);
        System.out.println("byte:"+c);
        System.out.println("long:"+e);
        System.out.println("float:"+f);
        System.out.println("double:"+d);
        System.out.println("char:"+h);
        System.out.println("boolean:"+k);
        System.out.println("boolean:"+r);
        System.out.println(Short.SIZE);
        System.out.println(Byte.SIZE);
        System.out.println(Short.MAX_VALUE);
        System.out.println(Short.MIN_VALUE);
        System.out.println(Long.MAX_VALUE);
        System.out.println(Long.MIN_VALUE);
    }
}*/


//TYPE CONVERSION
// WIDENING (OR) IMPLICIT
/*public class practice{
    public static void main(String[] args){
        int a=5;
        double b=a;
        System.out.println(a);
        System.out.println(b);
    }
}*/

//NARROWING (OR) EXPLICIT
/*public class practice{
    public static void main(String[] args){
        float f=5.6f;
        int a=(int) f;
        System.out.println(f);
        System.out.println(a);
    }
}*/


//OPERATORS
//ARITHMETIC OP
/*public class practice{
    public static void main(String[] args){
        int a=10,b=3;
        System.out.println("add="+(a+b));
        System.out.println("sub="+(a-b));
        System.out.println("mul="+(a*b));
        System.out.println("div="+(a/b));
        System.out.println("mod="+(a%b));
    }
}*/

//ASSIGNMENT OP
/*public class practice{
    public static void main(String[] args){
        int a=1;
        System.out.println("a+=3:"+(a+=3));//f=f+3=4
        System.out.println("a-=3:"+(a-=2));//f=4-2=2
        System.out.println("a*=3:"+(a*=4));//f=2*4=8
        System.out.println("a/=3:"+(a/=3));//f=8/3=2
        System.out.println("a%=3:"+(a%=3));//f=2%3=2
    }
}*/

//RELATIONAL OP
/*public class practice{
    public static void main(String[] args){
        int a=1,b=2;
        System.out.println("a==b:"+(a==b));
         System.out.println("a>b:"+(a>b));
          System.out.println("a<b:"+(a<b));
           System.out.println("a>=b:"+(a>=b));
            System.out.println("a<=b:"+(a<=b));
             System.out.println("a!=b:"+(a!=b));
    }
}*/

//LOGICAL OP
/*public class practice{
    public static void main(String[] args){
        boolean a=true,b=false;
        System.out.println("a && b:"+(a && b));
        System.out.println("a || b:"+(a || b));
        System.out.println("!a:"+(!a));
    }
}*/

//UNARY OP
/*public class practice{
    public static void main(String[] args){
        int a=1,b=2;
        System.out.println("postinc:"+(a++));
        System.out.println("preinc:"+(++a));
        System.out.println("postdec:"+(b--));
        System.out.println("preinc:"+(--b));
    }
}*/

//TERNARY OP
/*public class practice{
    public static void main(String[] args){
        int a=1,b=2,max;
        max=(a<b) ? b : a;
        System.out.println("max="+max);
    }
}*/