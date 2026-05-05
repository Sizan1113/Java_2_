class passByValue {
    public static void passV(int x){
        x = 100;
        System.out.println(x);
    }
}

class passRef {
    int num = 10;
    String name = "Sizan";
}

class factD {
    public int facto(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        return n * facto(n - 1);
    } 
}

public class printStatements {

    public static void main(String[] args) {
       
        int a = 50;
        passByValue p = new passByValue();
        p.passV(a);
        System.out.println("Pass by value: " + a);

        passRef R = new passRef();
        passRef R1 = R;

        System.out.println(R.num);
        System.out.println(R.name);

        factD D = new factD();
        System.out.println("Factorial: " + D.facto(5));
    }
}