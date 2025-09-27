import java.io.FileNotFoundException;
import java.util.*;
import java.io.File;
public class PartTwo {
    public static class TreeNode{
        Character value;
        TreeNode left;
        TreeNode right;

        TreeNode(Character value){
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }

    public static class MorsecodeTree{
        private final TreeNode root;

        public MorsecodeTree(){
            root = new TreeNode(null);
            build();
        }

        private void build(){
            insert("e", ".");
            insert("t", "-");
            insert("i", "..");
            insert("a", ".-");
            insert("n", "-.");
            insert("m", "--");
            insert("s", "...");
            insert("u", "..-");
            insert("r", ".-.");
            insert("w", ".--");
            insert("d", "-..");
            insert("k", "-.-");
            insert("g", "--.");
            insert("o", "---");
            insert("h", "....");
            insert("v", "...-");
            insert("f", "..-.");
            insert("l", ".-..");
            insert("p", ".--.");
            insert("j", ".---");
            insert("b", "-...");
            insert("x", "-..-");
            insert("c", "-.-.");
            insert("y", "-.--");
            insert("z", "--..");
            insert("1", ".----");
            insert("2", "..---");
            insert("3", "...--");
            insert("4", "....-");
            insert("5", ".....");
            insert("6", "-....");
            insert("7", "--...");
            insert("8", "---..");
            insert("9", "----.");
            insert("0", "-----");

        }

        private void insert(String letter, String code) {
            TreeNode current = root;
            for (char symbol : code.toCharArray()) {
                if (symbol == '.') {
                    if (current.left == null) {
                        current.left = new TreeNode(null);
                    }
                    current = current.left; // Move left for dot
                } else if (symbol == '-') {
                    if (current.right == null) {
                        current.right = new TreeNode(null);
                    }
                    current = current.right; // Move right for dash
                }
            }
            current.value = letter.charAt(0); // Assign letter to the node
        }

        //String encode(String word){}

        public String decode(String morse) {
            StringBuilder decodedMessage = new StringBuilder();
            String[] codes = morse.trim().split(" ");

            for (String code : codes) {
                TreeNode current = root; // Start from the root for each Morse code letter
                for (char symbol : code.toCharArray()) {
                    if (symbol == '.') {
                        current = current.left; // Move left for dot
                    } else if (symbol == '-') {
                        current = current.right; // Move right for dash
                    }
                }
                if (current != null && current.value != null) {
                    decodedMessage.append(current.value); // Append decoded letter
                }
                decodedMessage.append(" "); // Space between words
            }
            return decodedMessage.toString().trim(); // Remove trailing space
        }
    }

    public static void main(String[] args){
        MorsecodeTree morsecodeTree = new MorsecodeTree();

        String input = "...---...";
        System.out.println("Before decode: " + input);
        System.out.println("After decode: " + morsecodeTree.decode(input));
    }
}
