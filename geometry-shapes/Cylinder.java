class Cylinder extends ThreeDimensionalShape {
    double radius, height;

    Cylinder(double r, double h) {
        this.radius = r;
        this.height = h;
    }

    public double getArea() {
        return 2 * Math.PI * radius * (radius + height);
    }

    public double getVolume() {
        return Math.PI * radius * radius * height;
    }

    public String describe() {
        return "Cylinder (r=" + radius + ", h=" + height + ")";
    }
}
