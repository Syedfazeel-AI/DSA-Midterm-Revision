package Recursion;

public class array {
    void print(int arr[], int n){
        if (n == arr.length) {
            return;
        }
        System.out.println(arr[n]);
        print(arr, n + 1);
    }
    public static void main(String[] args) {
        array a = new array();
        int arr[] = {1, 2, 3, 4, 5};
        a.print(arr, 0);
    }
}
