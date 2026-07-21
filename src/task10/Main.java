public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        LuckyNumber lucky = new LuckyNumber(n);

        System.out.println(lucky.check());
    }
}
