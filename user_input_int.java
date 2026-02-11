import java.lang.System;
import java.util.Scanner;


public class user_input_int{
    public static void main(String[] args){
    Scanner scn=new Scanner(System.in);
int a=scn.nextInt();
System.out.println("The value of a is"+a);
    }
}


class user_input_float{
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        float f=scn.nextFloat();
        System.out.println("The valuse of f is:"+f);
    }
}

class addition{
    public static void main(String[] args){
        System.out.println("enter the first number");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println("enter second number");
        int b=sc.nextInt();
        int sum=a+b;
        System.out.println("the sum is:"+sum);
        
    }
}