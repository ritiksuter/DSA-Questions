package Java.Recursion;

public class NameNTimes {
    public static void main(String[] args) {
        printNTimesReverse(0, 4);
    }

    static void printNTimes(int i, int n) {
        if (i == n) {
            return;
        }
        System.out.println("Ritik -> " + i);
        printNTimes(i + 1, n);
    }

    static void printNTimesReverse(int i, int n) {
        if (i == n) {
            return;
        }
        printNTimesReverse(i + 1, n);
        System.out.println("Ritik -> " + i);
    }

    static void printNTimesReverse(int n) {
        if (n == 0) {
            return;
        }
        System.out.println("Ritik -> " + n);
        printNTimesReverse(n - 1);
    }
}