class Car{
    int speed;

}
public class Prac{
    public static void main(String[] args) {
        Car c = new Car();
        c.speed = 100;

        Car c1;
        c1 = c;
        c1.speed = 200;
        System.out.println(c.speed);

        int a = 10;
        
       int  x = a ;

       System.out.println(a);
       System.out.println(x);
       

    }
}
