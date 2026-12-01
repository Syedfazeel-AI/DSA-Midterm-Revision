package Recursion;

public class Counting {
    int count(int n){
        if (n >= 10){
            return n;
        }
        System.out.println(n);
        return count(n + 1);
    }
    public static void main(String[] args) {
        Counting c = new Counting();
        c.count(1);
    }
}
