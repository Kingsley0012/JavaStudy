public class Cars {
    private boolean engine = true;
    private int cylinder;
    private String name;
    private int wheels = 4;

    public Cars(int cylinder, String name) {
        this.cylinder = cylinder;
        this.name = name;
    }

    public String startEngine() {
        return "The " + this.getClass().getSimpleName() + " engine is starting";
    }

    public String accelerate() {
        return "The " + this.getClass().getSimpleName() + " is accelerating";
    }

    public String brake() {
        return "The " + this.getClass().getSimpleName() + " is breaking";
    }

    public int getCylinder() {
        return cylinder;
    }

    public String getName() {
        return name;
    }

}

class Mitsubushi extends Cars {

    public Mitsubushi(int cylinder, String name) {
        super(cylinder, name);
    }

    @Override
    public String startEngine() {
        return super.startEngine();
    }

    @Override
    public String accelerate() {
        return super.accelerate();
    }

    @Override
    public String brake() {
        return super.brake();
    }
}

class Holden extends Cars {

    public Holden(int cylinder, String name) {
        super(cylinder, name);
    }

    @Override
    public String startEngine() {
        return super.startEngine();
    }

    @Override
    public String accelerate() {
        return super.accelerate();
    }

    @Override
    public String brake() {
        return super.brake();
    }

}

class Ford extends Cars{

    public Ford(int cylinder, String name) {
        super(cylinder, name);
    }

    @Override
    public String startEngine() {
        return super.startEngine();
    }

    @Override
    public String accelerate() {
        return super.accelerate();
    }

    @Override
    public String brake() {
        return super.brake();
    }
}
