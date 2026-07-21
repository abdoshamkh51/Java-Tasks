import java.util.Scanner;

class Adder {
    private int a, b;

    public Adder(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public int addWithoutCarry() {
        return a ^ b;
    }
}
