import java.util.Scanner;

public class Operators{
    public static void main(String[] args) {
        
        int x= 10;
        System.out.println(x);
        x++;
        System.out.println(x);
        ++x;

        System.out.println(x);
        int su = ++x + x++;
        System.out.println(su);
        --x;
        System.out.println(x);
        x--;
        System.out.println(x);
        int result = --x - x--;
        System.out.println(result);
        System.out.println(x);

    }
}