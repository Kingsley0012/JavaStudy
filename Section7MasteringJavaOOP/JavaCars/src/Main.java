public class Main {
    static void main() {
        Cars ford = new Ford(4, "Ford");
        Cars holden = new Holden(6, "Holden");
        Cars mitsubushi = new Mitsubushi(8, "Mitsubushi");

        System.out.printf("""
                %s
                %s
                %s
                %s
                %s
                """, ford.startEngine(), ford.accelerate(), ford.brake(), holden.startEngine(), mitsubushi.startEngine());
    }
}
