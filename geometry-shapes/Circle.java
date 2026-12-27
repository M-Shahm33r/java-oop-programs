class Circle extends TwoDimensionalShape {
    double radius;

    Circle(double r) { 
        this.radius = r; }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public String describe() {
        return "Circle (radius=" + radius + ")";
    }
}
