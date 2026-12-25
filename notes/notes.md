<style>
    * {
    background-color: white;
    color:black;
}

h1 {
    color: #0dd6e7;
    &:hover {
        color: green;
    }
}
</style>

# JAVA COMMENTS

1. single line comment->`//`
2. multiline comment->`/*...*/`

# VARIABLES

DEFINITION : it is a container for storing the data values...

1. syntax=>`data type varibalname=value;`
2. example: `int a=10;`

RULES

1. variable name should be A-Z ,a-z,0-9 ,\_,$
2. no digit for first character
3. blank space(or) white spaces are not supported
4. key words cannpt be used
5. case sensitive
6. left hand side should be variable name

# MEMORY

1. 1 nible=4 bits
2. 1 byte=8 bits
3. 1 kilo byte=1024 bytes
4. 1 mega byte=1024 kb
5. 1 giga bye=1024 mg
6. 1 tera byte=1024 gb
7. 1 peta byte=1024 tb

# DATATYPES

DEFINITON : type of a value</br>

TYPES OF DATA TYPES</br>

1. PRIMITIVE DATA TYPE
2. NON-PRIMITIVE DATATYPE

<B>PRIMITIVE DATATYPE</b>

1. numeric=integer,float(decimal)
2. non numeric=character,boolean

<B>NON-PRIMITIVE DATATYPE</B>

1. string
2. class
3. interface
4. arrays
5. collections

# 1.INTEGER

BYTE->1 byte->default->0 : -128 to +127</br>
SHORT->2 bytes->default->0 : -32678 to +32767</br>
INT->4 bytes->default->0 : -2147482648 to +2147483647</br>
LONG->8 bytes->default->0 : -9223372036854775808 to +9223372036854775807

# 2.FLOAT

FLOAT->4 bytes->0.0f : 6 to 7 decimal digits(single precision)</br>
DOUBLE->8 bytes->0.0d : 15 to 16 decimal digits(double precision)

# 3.CHAR

CHAR->2 bytes->''

# 4.BOOLEAN

1 BIT</br>
TRUE</br>
FLASE</br>
DEFAULT VALUE->FALSE

# 5.STRING

DEFAULT VALUE->NULL

# TYPE CONVERSION

1. WIDENING CONVERSION->NO LOSS OF DATA(AUTOMATICALLY) (OR) IMPLICIT TYPE
2. NARROWING CONVERSION->LOSS OF DATA(MANUALLY) (OR) EXPLICIT TYPE<BR>
   ONE DATA TYPE---->ANOTHER DATA TYPE<BR>
   BYTE->SHORT->INT->LONG->FLOAT->DOUBLE(SMALL->BIG)<BR>
   DOUBLE->FLOAT->LONG->INT->SHORT->BYTE(BIG->SMALL)

# OPERATORS

OPERATOR IS A SYMBOL<BR>
EX: A+B<BR>
WHERE A&B=OPERAND<BR>
+=OPERATOR<BR>
A+B=EXPRESSION

1. ARITHMETIC OP(+,-,\*,/,%)
2. ASSIGNMENT OP(=,+=,-=,\*=,/=,%=)
3. RELATIONAL OP(==,>,<,>=,<=,!=)
4. LOGICAL OP(&&,||,!)
5. UNARY OP(+,-,++,--)
6. BITWISE OP(&,|,^,~,>>,<<,>>>)
7. TERNARY OP(?,:)

# CONTROL STATEMENTS

3 types<br>
1.decision making or conditional statements<br>
2.looping statements<br>
3.jumping statements<br>

1. DECISION MAKING OR CONDITIONAL STATEMENTS<BR>
   IF,IF ELSE,NESTED IF,IF ELSE IF,SWITCH
2. LOOPING STATEMENTS OR ITERATIVE<BR>
   WHILE,DO WHILE,FOR
3. JUMPING STATEMENTS<BR>
   BREAK, CONTINUE, RETURN

# DECISION MAKING OR CONDITIONAL STATEMENTS

1. IF<br>
   syntax->if(condition){
   //statement
   }
2. IF ELSE<br>
   syntax->if(condition){
   //statement
   }
   else{
   //statement
   }
3. IF ELSE IF<br>
   syntax->if(condition){
   // statement
   }
   else if(condition){
   // statement
   }
   else{
   //statement
   }
4. NESTED IF<BR>
   syntax->if(condition){
   if(condition){
   //statement
   }
   }
   else{
   //statement
   }
5. SWITCH<br>
   switch(...){
   case 1:
   break;
   case 2:
   break;
   default:
   }

# LOOPING STATEMENTS OR ITERATIVE

1. FOR <BR>
   syntax->for(intialization;condition;updation){
   //body
   }
2. WHILE<BR>
   syntax->while(condition){
   //body
   }
3. DO WHILE<br>
   syntax->
   do{
   //body
   }
   while(condition);

# JUMPING STATEMENTS

1. BREAK-stop the iteration
2. continue-skip the current iteration

<!-- ```java
System.out.println("helloo")
``` -->
<!-- --- lines
_italic_
__bold__ -->
