package Recursion;

public class Factorial {    
    int fact(int n) {
        if (n == 0)
            return 1;
        return n * fact(n - 1);
    }

    public static void main(String[] args) {
        Factorial f = new Factorial();
        int result = f.fact(5);
        System.out.println("Factorial of 5 is: " + result);
    }
}
