import java.util.Scanner;

public class Printer {
    private float tonerLevel;
    private int pagesPrinted;
    private boolean duplex;



    public float addToner() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter toner level: ");
        tonerLevel = input.nextInt();
        if (tonerLevel > 100) {
            tonerLevel = 100;

            return tonerLevel;
        } else if (tonerLevel < 0) {
            return -1;
        }
        System.out.println(tonerLevel);
        return tonerLevel;
    }

    public int printPages() {
        Scanner input = new Scanner(System.in);
        System.out.println("How many pages to you want to be printed: ");
        String SpagesPrinted = input.nextLine();
        int pagesPrinted = Integer.parseInt(SpagesPrinted);
        System.out.print("Do you want to duplex (yes/no): ");
        String Duplex = input.nextLine();

        boolean duplex = Duplex == "yes" ? true : false;

        if (duplex) {
            pagesPrinted = pagesPrinted * 2;
        }
        float tonerRequired = (pagesPrinted * 2f) * 0.2f;
        tonerLevel -= tonerRequired;
        System.out.println("Current Toner level: " + (getTonerLevel() + tonerRequired));
        if (tonerLevel < 0.0f) {
            System.out.printf("""
                        Toner level required: %f%%
                        """, tonerRequired);
            tonerLevel += tonerRequired;
            addToner();
        }

        System.out.printf("""
                    The total pages printed are: %d
                    The toner remaining is: %f%%
                    The printer printed both at the front and the back of the page.
                    """, (pagesPrinted * 2), tonerLevel);
        return pagesPrinted;
    }
    public float getTonerLevel() {
        return tonerLevel;
    }


}
