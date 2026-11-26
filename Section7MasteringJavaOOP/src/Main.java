public class Main {

    public static void main(String[] args) {
        System.out.println("sh");
        printInformation("Shazam");
        printInformation("");

        String name = "Kingsley";

        if (name.equals("KingSley")) {
            System.out.println("my name is kingsley");
        }
        if (name.equalsIgnoreCase("Kingsley")) {
            System.out.println("my name is Kingsley again");
        }
        if (name.contains("Kingsley")) {
            System.out.println("my name as a boolean");
            System.out.println(name.contains("Kingsley"));
        }

    }

    public static void printInformation(String value) {
        int length = value.length();
        try {
            System.out.printf("""
                The length: %d
                The First char: %c
                The Last char: %c
                """, length, value.charAt(0), value.charAt(length -1));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.printf("""
                The length: %d

               
                """, length);
        }

    }
}
