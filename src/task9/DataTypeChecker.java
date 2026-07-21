import java.util.Scanner;

class DataTypeChecker {
    private long n, k, a;

    public DataTypeChecker(long n, long k, long a) {
        this.n = n;
        this.k = k;
        this.a = a;
    }

    public String checkType() {
        long product = n * k;

        if (product % a != 0)
            return "double";

        long result = product / a;

        if (result <= Integer.MAX_VALUE)
            return "int";
        else
            return "long long";
    }
}

