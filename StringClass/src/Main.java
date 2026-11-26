public class Main {

    public static void main(String[] args) {
        System.out.println("sh");
        printInformation("Shazam");
    }

    public static void printInformation(String value) {
        int length = value.length();
        System.out.printf("""
                The length: %d
                The First char: %c
                The Last char: %c
                """, length, value.charAt(0), value.charAt(length -1));
    }
}
