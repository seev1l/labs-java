import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Lab5 {
    static boolean isWordChar(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '\'';
    }

    static boolean hasDoubleLetters(String word) {
        for (int i = 1; i < word.length(); i++) {
            if (Character.toLowerCase(word.charAt(i)) ==
                Character.toLowerCase(word.charAt(i - 1))) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) throws Exception {
        PrintStream out = new PrintStream(System.out, true, "UTF-8");
        Scanner in = new Scanner(System.in, "UTF-8");

        out.print("Enter English text: ");
        String text = in.nextLine();

        List<String> doubles = new ArrayList<>(); 
        StringBuilder rest = new StringBuilder();
        StringBuilder word = new StringBuilder();

        for (int i = 0; i <= text.length(); i++) {
            boolean inWord = i < text.length() && isWordChar(text.charAt(i));
            if (inWord) {
                word.append(text.charAt(i));
            } else {
                if (word.length() > 0) {
                    String w = word.toString();
                    if (hasDoubleLetters(w)) doubles.add(w);
                    else rest.append(w);
                    word.setLength(0);
                }
                if (i < text.length()) rest.append(text.charAt(i));
            }
        }

        String remaining = rest.toString().replaceAll(" {2,}", " ").trim();

        out.println("Words with doubled letters: " + String.join(" ", doubles));
        out.println("Remaining text: " + remaining);
    }
}