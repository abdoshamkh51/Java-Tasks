public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        long k = sc.nextLong();
        long a = sc.nextLong();

        DataTypeChecker checker = new DataTypeChecker(n, k, a);

        System.out.println(checker.checkType());

    }
}
