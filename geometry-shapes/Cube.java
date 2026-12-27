class Cube extends ThreeDimensionalShape {
    double side;

    Cube(double s) { 
        this.side = s; }

    public double getArea() {
        return 6 * side * side;
    }

    public double getVolume() {
        return side * side * side;
    }

    public String describe() {
        return "Cube (side=" + side + ")";
    }
}
