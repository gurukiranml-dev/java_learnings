import java.util.Scanner;
class Example{
    void hello(){
    System.out.println("hello");

}

public static void main(String[] args){
    Example obj=new Example();
    obj.hello();
}
}

class Example2{
    void add(int a,int b){
        System.out.println(a+b);
    }
    public static void main(String[] args){
        Example2 obj=new Example2();
        obj.add(10,40);
    }
}