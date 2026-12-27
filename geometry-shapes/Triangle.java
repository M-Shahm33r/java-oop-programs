class Triangle extends TwoDimensionalShape {
    double base, height;

    Triangle(double b, double h) {
        this.base = b;
        this.height = h;
    }

    public double getArea() {
        return 0.5 * base * height;
    }

    public String describe() {
        return "Triangle (base=" + base + ", height=" + height + ")";
    }
}
