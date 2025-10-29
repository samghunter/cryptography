import java.util.Locale;

import static java.lang.Integer.parseInt;

public class Main {

    public static void main(String[] args) {

        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String key = "KEY";
        String pt = "helloooo mate hahahaha";
        pt = pt.toUpperCase();
        key = key.toUpperCase();
        pt = pt.replaceAll(" ", "");
        StringBuilder cipher = new StringBuilder();
        int keyCounter = 0;

        for(int i=0; i < pt.length(); i++){

            String ptString = "" + pt.charAt(i);

            if (keyCounter == key.length()) {
                keyCounter = 0;
            }

            String keyString = "" + key.charAt(keyCounter);
            keyCounter++;

            String mixedAlphabet = alphabet.substring(alphabet.indexOf(keyString)) + alphabet.substring(0, alphabet.indexOf(keyString));
            cipher.append(mixedAlphabet.charAt(alphabet.indexOf(ptString)));

        }
        System.out.println("cipher: " + cipher);
    }

}
