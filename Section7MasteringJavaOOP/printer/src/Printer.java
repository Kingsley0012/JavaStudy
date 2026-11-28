import java.util.Objects;
import java.util.Scanner;

public class Printer {
    private int tonerLevel;
    private int pagesPrinted;
    private boolean duplex;



    public int addToner() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter toner level: ");
        int initToner = input.nextInt();
        if (initToner > 100) {
            tonerLevel = 100;
            return initToner;
        } else if (initToner < 0) {
            return -1;
        }
        return tonerLevel;
    }

    public int printPages() {
        Scanner input = new Scanner(System.in);
        System.out.printf("How many pages to you want to be printed: ");
        int pagesPrinted = input.nextInt();
        System.out.println("Do you want to duplex (yes/no): ");
        String Sduplex = input.nextLine();
        if (Objects.equals(Sduplex, "yes")) {

            duplex = true;
        } else {
            duplex = false;
        }

        if (duplex) {
            tonerLevel = (int) (tonerLevel - (pagesPrinted * (0.2 * 2)));
            System.out.printf("""
                    The total pages printed is: %d
                    The toner remaining is: %d
                    The printer printed both at the front and the back of the page.
                    """, (pagesPrinted * 2), tonerLevel);
            return (pagesPrinted * 2);
        }
        tonerLevel = (int) (tonerLevel - (pagesPrinted * 0.2));
        System.out.printf("""
                The total pages printed is: %d
                The toner remaining is: %d
                The printer only printed on the front side.
                """, pagesPrinted, tonerLevel);
        return pagesPrinted;
    }


}
