public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char c = sc.next().charAt(0);

        Alphabet alphabet = new Alphabet(c);

        System.out.println(alphabet.nextLetter());

    }
}
