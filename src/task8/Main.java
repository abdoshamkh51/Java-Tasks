public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        long m = sc.nextLong();
        long k = sc.nextLong();

        Katryoshka kat = new Katryoshka(n, m, k);

        System.out.println(kat.maxKatryoshkas());
    }
}
