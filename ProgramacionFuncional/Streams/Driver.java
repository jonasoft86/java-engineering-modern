package ProgramacionFuncional.Streams;

class Driver {
    String name;
    double x, y;
    boolean available;

    Driver(String name, double x, double y, boolean available) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.available = available;
    }

    public String getName() { return name; }
    public double getX() { return x; }
    public double getY() { return y; }
    public boolean isAvailable() { return available; }
}
