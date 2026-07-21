public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        Interval interval = new Interval(a, b);

        System.out.println(interval.check());

    }
}
