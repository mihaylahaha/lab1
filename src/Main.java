import java.util.Scanner;

public class Main {

    private static boolean isCubePlusOne(int number) {
        if (number <= 0) return false;
        int wCube = number - 1;
        int w = (int) Math.round(Math.cbrt(wCube));
        return Math.pow(w, 3) == wCube;
    }

    public static void getNumbersThatSuitsToFormula(int n) {
        FibonacciNumber first = new FibonacciNumber(1, 1);
        FibonacciNumber second = new FibonacciNumber(2, 1);

        if (isCubePlusOne(first.getValueOfFibonacci())) {
            System.out.println("№" + first.getIndex() + " = " + first.getValueOfFibonacci() + " -> підходить (w^3 + 1)");
        }
        if (isCubePlusOne(second.getValueOfFibonacci())) {
            System.out.println("№" + second.getIndex() + " = " + second.getValueOfFibonacci() + " -> підходить (w^3 + 1)");
        }

        int counter = 3;
        while (counter <= n) {
            int val = first.getValueOfFibonacci() + second.getValueOfFibonacci();
            FibonacciNumber current = new FibonacciNumber(counter, val);

            if (isCubePlusOne(current.getValueOfFibonacci())) {
                System.out.println("№" + current.getIndex() + " = " + current.getValueOfFibonacci() + " -> підходить (w^3 + 1)");
            }

            first = second;
            second = current;
            counter++;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть кількість перших N чисел Фібоначчі: ");
        int ask = scanner.nextInt();

        System.out.println("\nРезультати:");
        getNumbersThatSuitsToFormula(ask);
    }
}
