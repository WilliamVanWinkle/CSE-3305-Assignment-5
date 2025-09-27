import java.util.*;
//node class
class TreeNode {
    Character value;
    TreeNode left;
    TreeNode right;

    TreeNode(Character value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }
}

//Binary tree for morse code
public class MorseCodeTree {
    private TreeNode root;

    //builds tree with morse code values

    public MorseCodeTree() {
        root = new TreeNode(null);
        buildTree();
    }
    private void buildTree() {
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

    // Insert a character into the tree
    private void insert(String letter, String code) {
        TreeNode current = root;
        for (char symbol : code.toCharArray()) {
            //if symbol is a dot, adds to the left
            if (symbol == '.') {
                if (current.left == null) {
                    current.left = new TreeNode(null);
                }
                current = current.left;
            }
            //if symbol is a dash, adds to the right
            else if (symbol == '-') {
                if (current.right == null) {
                    current.right = new TreeNode(null);
                }
                current = current.right;
            }
        }
        current.value = letter.charAt(0);
    }
    //decodes message from morse to string
    public String decode(String morse) {
        StringBuilder decodedMessage = new StringBuilder();
        String[] codes = morse.trim().split(" ");

        for (String code : codes) {
            TreeNode current = root;
            for (char symbol : code.toCharArray()) {
                if (symbol == '.') {
                    if (current != null) {
                        current = current.left;
                    }
                } else if (symbol == '-') {
                    if (current != null) {
                        current = current.right;
                    }
                }
            }
            if (current != null && current.value != null) {
                decodedMessage.append(current.value);
            }
            decodedMessage.append(" ");
        }
        return decodedMessage.toString().trim();
    }
    //encodes message from string to morse
    public String encode(String word){
        StringBuilder encodedMessage = new StringBuilder();
        for (char ch : word.toCharArray()) {
            if (Character.isLetter(ch)) {
                TreeNode current = root;
                StringBuilder code = new StringBuilder();
                if (findMorseCode(current, Character.toLowerCase(ch), code)) {
                    encodedMessage.append(code).append(" ");
                }
            } else if (ch == ' ') {
                encodedMessage.append("  ");
            }
        }
        return encodedMessage.toString().trim();
    }
    //method to find morse code
    private boolean findMorseCode(TreeNode node, char letter, StringBuilder code) {
        if (node == null) return false;
        if (node.value != null && node.value == letter) {
            return true;
        }

        // Check left for dot
        code.append('.');
        if (findMorseCode(node.left, letter, code)) return true;
        code.setLength(code.length() - 1); // Backtrack

        // Check right for dash
        code.append('-');
        if (findMorseCode(node.right, letter, code)) return true;
        code.setLength(code.length() - 1); // Backtrack

        return false;
    }

    public static void main(String[] args) {
        MorseCodeTree morseCodeTree = new MorseCodeTree();
        Scanner scan = new Scanner(System.in);

        System.out.println("Please choose an option: ");
        System.out.println("1. Encode");
        System.out.println("2. Decode");
        int choice = scan.nextInt();
        scan.nextLine();

        if (choice == 1) {
            System.out.println("Enter a word to encode:");
            String word = scan.nextLine();
            System.out.println("Encoded word: " + morseCodeTree.encode(word));
        }
        else if (choice == 2) {
            System.out.println("Enter Morse code to decode (Please put spaces in between each letter):");
            String morse = scan.nextLine();
            System.out.println("Decoded word: " + morseCodeTree.decode(morse));
        }
        else {
            System.out.println("Invalid option selected.");
        }

    }
}

