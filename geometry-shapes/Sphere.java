class Sphere extends ThreeDimensionalShape {
    double radius;

    Sphere(double r) { 
        this.radius = r; }

    public double getArea() {
        return 4 * Math.PI * radius * radius;
    }

    public double getVolume() {
        return (4.0 / 3) * Math.PI * Math.pow(radius, 3);
    }

    public String describe() {
        return "Sphere (r=" + radius + ")";
    }
}
