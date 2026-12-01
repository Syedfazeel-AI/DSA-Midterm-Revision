package Recursion;

public class TowerOfHanoi {

    static void solveHanoi(int n, char from, char aux, char to) {
        // Base Condition: if only one disk, move it from source to destination
        if (n == 1) {
            System.out.println("Move disk 1 from " + from + " to " + to);
            return;
        }

        // Step 1: Move (n-1) disks from Source -> Auxiliary (using Destination as helper)
        solveHanoi(n - 1, from, to, aux);

        // Step 2: Move the largest nth disk from Source -> Destination
        System.out.println("Move disk " + n + " from " + from + " to " + to);

        // Step 3: Move (n-1) disks from Auxiliary -> Destination (using Source as helper)
        solveHanoi(n - 1, aux, from, to);
    }

    public static void main(String[] args) {
        int n = 5; // Number of disks
        solveHanoi(n, 'A', 'B', 'C');
    }
}
