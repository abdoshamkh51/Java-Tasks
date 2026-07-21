import java.util.Scanner;

class Game {
    private int a, b, k;

    public Game(int a, int b, int k) {
        this.a = a;
        this.b = b;
        this.k = k;
    }

    public String getWinner() {
        boolean memo = (a % k == 0);
        boolean momo = (b % k == 0);

        if (memo && momo)
            return "Both";
        else if (memo)
            return "Memo";
        else if (momo)
            return "Momo";
        else
            return "No One";
    }
}
