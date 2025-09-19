public class FibonacciNumber {
    private final int index;
    private final int value;

    public FibonacciNumber(int index, int value) {
        this.index = index;
        this.value = value;
    }

    public int getValueOfFibonacci() {
        return value;
    }

    public int getIndex() {
        return index;
    }
}
