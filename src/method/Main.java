package method;

public class Main {
    public static void main(String[] args) {
        Understood num1 = new Understood();
         num1.a= 12;
         num1.b= 13;
         num1.print();

    }

}
class Understood{
    int a ;
    int b;
    void print(){
        System.out.println(a+b);
    }
}