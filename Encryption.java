
package za.ac.tut.ui.Encryption;



public class Encryption {
    public static String encrypt(String message) {
        StringBuilder builder = new StringBuilder();
        for (char c : message.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                builder.append((char) ((c - base + 3) % 26 + base));
            } else {
                builder.append(c);
            }
        }
        return builder.toString();
    }
}
