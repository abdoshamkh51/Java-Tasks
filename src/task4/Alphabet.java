import java.util.Scanner;

class Alphabet {
    private char c;

    public Alphabet(char c) {
        this.c = c;
    }

    public char nextLetter() {
        if (c == 'z')
            return 'a';
        return (char) (c + 1);
    }
}
