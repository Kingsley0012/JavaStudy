public class StringMethods {
    public static void main(String[] args) {
        String birthDate = "20/03/1989";
        int startingIndex = birthDate.indexOf("1989");
        System.out.printf("""
                Starting index: %d
                Birth Year: %s
                month: %s
                day: %s
                """, startingIndex, birthDate.substring(startingIndex), birthDate.substring(3, 5),
                birthDate.substring(0, 2));
        String newDate = String.join("/", "25", "09", "1999");
        System.out.println(newDate);
        newDate = "10";
        newDate = newDate.concat("/");
        newDate = newDate.concat("11");
        newDate = newDate.concat("/");
        newDate = newDate.concat("1989");
        System.out.println(newDate);
    }
}
