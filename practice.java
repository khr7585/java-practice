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

//DECISION MAKING OR CONDITIONAL STATEMENETS
//IF
/*public class practice{
    public static void main(String[] args){
        int x=10;
        int y=20;
        if(x>5){
            System.out.println("x is greater than 15");
        }
    }
}*/

//IF ELSE
/*public class practice{
     public static void main(String[] args){
        int x=10;
        if(x>15){
            System.out.println("x is greater than 10");
        }
        else{
            System.out.println("x is less than 15");
        }
     }
}*/

//IF ELSE IF
/*public class practice{
     public static void main(String[] args){
        int x=10;
        if(x>10){
            System.out.println("x is greater than 10");
        }
        else if(x==10){
            System.out.println("x is equal to 10");
        }
        else{
            System.out.println("x is less than 10");
        }
     }
}*/

//NESTED IF
/*public class practice{
     public static void main(String[] args){
        int x=10;
        if(x>1){
            System.out.println("x is greater than 10");
            if(x==11){
                System.out.println("x is equal to 10");
            }
        }
        else{
            System.out.println("x is less than 10");
        }
     }
}*/

//SWITCH
/*public class practice{
     public static void main(String[] args){
        switch(20){
            case 10:
                System.out.println("hello");
                break;
        case 20:
            System.out.println("welcome");
            break;
     default:
        System.out.println("not define");
        }
    }
}*/

//LOOPING STATEMENTS OR ITERATIVE
//FOR
/*public class practice{
     public static void main(String[] args){
        for(int i=0;i<10;i++){
            System.out.println("for loop i="+i);
        }
    }
}*/

//WHILE
/
/*public class practice{
     public static void main(String[] args){
        int i=10;
        while(i<20){
            System.out.println("hello");
            i++;
        }
     }
}*/

//DO WHILE
/*public class practice{
     public static void main(String[] args){
        int i=10;
        do{
            System.out.println("hello");
        }
        while(i<15);
     }
}*/

//JUMPING STATEMENTS
//BREAK
/*public class practice{
     public static void main(String[] args){
        for(int i=1;i<10;i++){
            if(i==4){
                break;
            }
            System.out.println("hello");
        }
     }
}*/

//CONTINUE
/*public class practice{
     public static void main(String[] args){
for(int i=0;i<10;i++){
    if(i==4){
        continue;
    }
    System.out.println(i);
}
     }
}*/

//