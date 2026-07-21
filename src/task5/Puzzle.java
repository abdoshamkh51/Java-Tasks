import java.util.Scanner;

class Puzzle {
    private long a, b, c;
    private long d;

    public Puzzle(long a, long b, long c, long d) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }

    public boolean canSolve() {
        return (a + b + c == d) ||
               (a + b - c == d) ||
               (a + b * c == d) ||
               (a - b + c == d) ||
               (a - b - c == d) ||
               (a - b * c == d) ||
               (a * b + c == d) ||
               (a * b - c == d) ||
               (a * b * c == d);
    }
}
